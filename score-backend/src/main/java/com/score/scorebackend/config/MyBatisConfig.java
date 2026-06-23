package com.score.scorebackend.config;

import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import javax.sql.DataSource;

@Configuration
@MapperScan("com.score.scorebackend.mapper")
public class MyBatisConfig {

    @Bean
    public SqlSessionFactoryBean sqlSessionFactory(DataSource dataSource) throws Exception {
        SqlSessionFactoryBean factoryBean = new SqlSessionFactoryBean();
        // 绑定数据源
        factoryBean.setDataSource(dataSource);
        // 映射文件路径
        Resource[] resources = new PathMatchingResourcePatternResolver()
                .getResources("classpath:mapper/*.xml");
        factoryBean.setMapperLocations(resources);
        // 实体类别名包
        factoryBean.setTypeAliasesPackage("com.score.scorebackend.entity");
        // 开启下划线转驼峰
        org.mybatis.spring.boot.autoconfigure.ConfigurationCustomizer customizer = configuration -> {
            configuration.setMapUnderscoreToCamelCase(true);
            configuration.setLogImpl(org.apache.ibatis.logging.stdout.StdOutImpl.class);
        };
        customizer.customize(factoryBean.getObject().getConfiguration());
        return factoryBean;
    }
}