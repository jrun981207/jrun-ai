package com.run.utils;

import org.apache.commons.compress.utils.Lists;

import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.JarURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.*;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.stream.Collectors;

public class ScanningFileUtil {
    private Set<Class<?>> classes;
    private ClassLoader classLoader = ScanningFileUtil.class.getClassLoader();//默认使用的类加载器

    public Map<String,List<Map<String, Object>>> packageName() throws Exception {
        Set<Class<?>> classes = searchClasses("com.run",true);

        List<Class<?>> anEnums = classes.stream().filter(
                v -> v.getName().endsWith("Enum")
        ).collect(Collectors.toList());
        List<String> aClass = anEnums.stream().map(v -> v.getName().replace("class ","")).collect(Collectors.toList());
        Map<String,List<Map<String, Object>>> lists =  new HashMap<String,List<Map<String, Object>>>();
        for(String word : aClass){
            List<Map<String, Object>> allEnumByClassName = this.getAllEnumByClassName(word);
            String[] enumNameArray = word.split("\\.");
            lists.put(enumNameArray[enumNameArray.length-1],allEnumByClassName);
        }
        System.err.println("参数值"+JsonUtils.objectToJson(lists));
        return lists;
    }

    public Set<Class<?>> searchClasses(String classPath, boolean needSearchInJar){
        classes = new LinkedHashSet<Class<?>>();
        try {
            if(needSearchInJar) {
                Enumeration<URL> urls = classLoader.getResources(classPath.replace(".", "/"));
                while (urls.hasMoreElements()) {
                    URL url = urls.nextElement();
                    String protocol = url.getProtocol();
                    if ("file".equals(protocol)) {
                        // 本地自己可见的代码
                        findClassLocal(url.toURI(), classPath);
                    } else if ("jar".equals(protocol)) {
                        // 引用jar包的代码
                        findClassJar(url, classPath.replace(".", "/"));
                    }
                }
            }else{
                URI uri = classLoader.getResource(classPath.replace(".", "/")).toURI();
                findClassLocal(uri, classPath);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return classes;
    }

    /**
     * 本地查找
     */
    private void findClassLocal(URI uri, String packName)throws Exception{
        File file = new File(uri);
        file.listFiles(new FileFilter() {
            public boolean accept(File chiFile) {
                if(chiFile.isDirectory()){
                    String subPackName =  packName+"."+chiFile.getName();
                    try {
                        URI subUrl = classLoader.getResource(subPackName.replace(".", "/")).toURI();
                        findClassLocal(subUrl,subPackName);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }else if(chiFile.getName().endsWith(".class")){
                    Class<?> clazz = null;
                    try {
                        clazz = classLoader.loadClass(packName + "." + chiFile.getName().replace(".class", ""));
                    } catch (ClassNotFoundException e) {
                        e.printStackTrace();
                    }
                    classes.add(clazz);
                    return true;
                }
                return false;
            }
        });

    }

    /**
     * jar包查找
     * @param url
     */
    private void findClassJar(URL url,String pathName) throws IOException {
        JarFile jarFile  = null;
        try {
            JarURLConnection jarURLConnection  = (JarURLConnection )url.openConnection();
            jarFile = jarURLConnection.getJarFile();
        } catch (IOException e) {
            throw new RuntimeException("未找到策略资源");
        }
        System.out.println("jar包情况"+url);
        Enumeration<JarEntry> jarEntries = jarFile.entries();
        while (jarEntries.hasMoreElements()) {
            JarEntry jarEntry = jarEntries.nextElement();
            String jarEntryName = jarEntry.getName();

            if(jarEntryName.contains(pathName) && !jarEntryName.equals(pathName+"/")){
                //递归遍历子目录
                if(jarEntry.isDirectory()){
                    String clazzName = jarEntry.getName().replace("/", ".");
                    int endIndex = clazzName.lastIndexOf(".");
                    String prefix = null;
                    if (endIndex > 0) {
                        prefix = clazzName.substring(0, endIndex);
                    }
                    prefix = prefix.replace(".", "/");
                    Enumeration<URL> subUrls = classLoader.getResources(prefix);
                    while (subUrls.hasMoreElements()) {
                        URL subUrl = subUrls.nextElement();
                        if (subUrl.getPath().startsWith(url.getPath())) {//子目录以父目录作为开始，保证是同一个jar包内
                            findClassJar(subUrl,prefix);
                        }
                    }

                }
                if(jarEntry.getName().endsWith(".class")){
                    Class<?> clazz = null;
                    try {
                        clazz = classLoader.loadClass(jarEntry.getName().replace("/", ".").replace(".class", ""));
                    } catch (ClassNotFoundException e) {
                        e.printStackTrace();
                    }
                    classes.add(clazz);
                }
            }

        }

    }
    public static List<Map<String,Object>> getAllEnumByClassName(String className) throws Exception {
        // 1.得到枚举类对象
        Class<Enum> clz = (Class<Enum>) Class.forName(className);
        // 2.得到所有枚举常量
        Object[] objects = clz.getEnumConstants();
        Method[] fields = clz.getDeclaredMethods();
        List<String> getMethod = Lists.newArrayList();
        for(Method method : fields){
            String methodString = method.getName().startsWith("get") ? method.getName() : "";
            getMethod.add(methodString);
        }
        List<String> collect = getMethod.stream().filter(v -> !v.equals("")).collect(Collectors.toList());
        Method getCode = clz.getMethod("getValue".equals(collect.get(0)) == true ?collect.get(0):collect.get(1));
        Method getMessage = clz.getMethod("getValue".equals(collect.get(0)) == false ?collect.get(0):collect.get(1));
        List<Map<String,List<Map<String, Object>>>> list = new ArrayList<Map<String,List<Map<String, Object>>>>();
        Map<String, Object> map = null;
        Map<String,List<Map<String, Object>>> maps = null;
        List<Map<String,Object>> list1 = Lists.newArrayList();
        for (Object obj : objects) {
            map = new HashMap<String, Object>();
            map.put("value", getMessage.invoke(obj));
            map.put("label", getCode.invoke(obj));
            list1.add(map);
        }
        return list1;
    }
}
