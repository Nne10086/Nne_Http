springboot+mybatis经典三层构造：

    mapper层：自定义接口继承basemapper<javabean>，内含一堆方法
            mybatis自动生成实现类对象baseMapper
    
    Service层：自定义接口继承IService<javabean>，IService内含大量CRUD方法
            该层用于自定义方法等等待ServiceImp层实现

    ServiceImp层：继承ServiceImp<mapper接口，javabean>，实现Service层
            该层用于实现Service自定义方法，通过baseMapper调用mapper内部方法实现
            ServiceImp类专门用于实现IService中一堆CRUD方法，ServiceImp本质调用mapper方法实现