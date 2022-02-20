package com.ose.module.sys.controller;


import cn.dev33.satoken.annotation.SaCheckLogin;
import com.ose.module.sys.model.SystemDictionary;
import com.ose.module.sys.model.vo.DictionaryVO;
import com.ose.module.sys.service.SystemDictionaryService;
import com.ose.utils.PageUtils;
import com.ose.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

/**
 * <p>
 * 系统数据字典 前端控制器
 * </p>
 *
 * @author astupidcoder
 * @since 2022-02-13
 */
@RestController
@RequestMapping("/sys/dictionary/")
public class SystemDictionaryController {
    @Autowired
    private SystemDictionaryService dictionaryService;

    /**
     * 获取字典树列表
     * @return
     */
    @SaCheckLogin
    @GetMapping("list")
    public R dictionaryList(){
        return R.ok(dictionaryService.getDictionaryList());
    }

    /**
     * 添加字典、字典项
     * @param dictionaryVO
     * @return
     */
    @SaCheckLogin
    @PostMapping("save")
    public R dictionarySave(@RequestBody DictionaryVO dictionaryVO){
        SystemDictionary systemDictionary = dictionaryService.saveInfo(dictionaryVO);
        return R.ok(systemDictionary);
    }

    /**
     * 更新字典、字典项
     * @param dictionaryVO
     * @return
     */
    @SaCheckLogin
    @PostMapping("update")
    public R dictionaryUpdate(@RequestBody DictionaryVO dictionaryVO){
        dictionaryService.updateInfo(dictionaryVO);
        return R.ok();
    }

    /**
     * 删除字典、字典项
     */
    @SaCheckLogin
    @GetMapping("del/{id}")
    public R dictionaryDel(@PathVariable("id") String id){
        dictionaryService.del(id);
        return R.ok();
    }

    /**
     * 获取字典项
     * @param params
     * @return
     */
    @SaCheckLogin
    @GetMapping("itemList")
    private R dictionaryItemList(@RequestParam  HashMap<String, Object> params){
        return  R.ok(dictionaryService.getDictionaryItemList(params));
    }

}
