Rrofile:方便不同环境适配

application-环境名.yml   配置不同环境的配置文件

默认配置文件中（没有 -环境名 的properties），**spring.profiles.active=环境名  可以实现切换配置文件**

**@Profile:用于方法或类，表示指定环境才有用，例如@Profile("test")表示只有在test环境时才生效**


**Profile分组：多个环境为一组，同时启动
            properties文件中  spring.profiles.group.组名[0]=环境1 ， spring.profiles.group.组名[0]=环境2
                             两个组名一样，表示两个环境为一组
                             启动： spring.profiles.active=组名**