import com.run.module.sys.entity.SysUser;
import com.run.module.sys.service.ISysUserService;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

public class MyBatisPlusTest {
    @Autowired
    private ISysUserService sysUserService;

    @Test
    public void idTest() {
        SysUser sysUser = new SysUser();
        sysUser.setId(1L);
        sysUser.setUserCode("18229280781");
        sysUser.setUserName("18229280781");
        sysUser.setPassword("18229280781");
        sysUser.setMobile("18229280781");
        sysUser.setSex(1);
        sysUser.setEmail("18229280781");
        sysUserService.save(sysUser);
    }
}
