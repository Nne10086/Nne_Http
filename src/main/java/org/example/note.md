错误页面：静态资源包static下加入error包，error包下加入错误页面html
404，405等4系 网页错误 可用4xx代替
504，505等5系 服务器错误 可用5xx代替
SpringBoot会自动分辨是 4系错误 还是 5系错误，自己用不同错误html网页

上传文件： <form action="/file_up/test1" method="post" enctype="multipart/form-data">  enctype：上传方式
          <input type="file" name="file" multiple>                                   multiple：支持多个文件同时上传
           <button type="submit">上传</button>
后台用MultipartFile接受id为file的文件，用requestparam赋值，getOriginalFilename拼接安装路径，transferTo将缓存下放到硬盘

拦截器：配置拦截器并将拦截器放在容器
配置拦截器：类实现HandlerInterpector接口，实现prehandler前置拦截，posthandler后置拦截，afterCompletion请求完成后处理
一般用于登录，在前置拦截（prehandler）中加入逻辑，不拦截返回true，拦截返回false终止请求（一般reponse.sendRedirect重定向，重新发送请求）
拦截器放入容器：@Configuration手动加入配置，实现WebMvcConfiguration（自定义web相关配置接口），实现addInterceptors（添加拦截器）方法
            registry.addInterceptor(new myHandlerInterceptor())    //加入拦截器
                    .addPathPatterns("/**")                        //拦截所有网址,被拦截了返回false
                    .excludePathPatterns("/static/**" , "/login/test1" , "/error/404.html");    //放行登录页面网址（要放行错误页面）

JDBC：pom引入jdbc依赖，mysql驱动，Druid
Druid：（对druid与druid监视器做配置，yml中）
    stat-view-servlet：作为druid网页，可以查看druid数据
    web-stat-filter：负责记录druid的web请求数据
    filter的stat：负责记录druid的sql数据
（filters：引入）

SQL：1.编写mapper接口   2.编写domain用于给数据封装对象   3.编写访问入口
    编写mapper接口：@Mapper告诉mybatis这是mapper接口，加入返回domain对象的方法，用@Select标注，填入固定sql语句（#{}表占位，传入方法形参）
    编写domain：根据数据编写对应属性
    编写访问入口：创造mapper接口对象，标注@AutoWried自动填入（mybatis会自动生成mapper实现类），写返回domain的方法，并调用mapper接口的方法作为返回