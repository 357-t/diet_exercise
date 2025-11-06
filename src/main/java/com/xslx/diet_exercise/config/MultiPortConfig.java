//package com.xslx.diet_exercise.config;
//
//import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
//import org.springframework.boot.web.servlet.server.ServletWebServerFactory;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class MultiPortConfig {
//
//    @Bean
//    public ServletWebServerFactory webServerFactory() {
//        TomcatServletWebServerFactory factory = new TomcatServletWebServerFactory();
//        // 配置第一个端口
//        factory.addAdditionalTomcatConnectors(createConnector(8080));
//        // 配置第二个端口
//        factory.addAdditionalTomcatConnectors(createConnector(8081));
//        return factory;
//    }
//
//    // 创建 Tomcat 连接器
//    private org.apache.catalina.connector.Connector createConnector(int port) {
//        org.apache.catalina.connector.Connector connector = new org.apache.catalina.connector.Connector("org.apache.coyote.http11.Http11NioProtocol");
//        connector.setPort(port);
//        return connector;
//    }
//}