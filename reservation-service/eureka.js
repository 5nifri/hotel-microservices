const Eureka = require('eureka-js-client').Eureka;

const client = new Eureka({
    instance: {
        app: 'reservation-service',
        hostName: 'localhost',
        ipAddr: '127.0.0.1',
        port: {
            '$': 8082,
            '@enabled': true,
        },
        vipAddress: 'reservation-service',
        dataCenterInfo: {
            '@class': 'com.netflix.appinfo.InstanceInfo$DefaultDataCenterInfo',
            name: 'MyOwn',
        },
    },
    eureka: {
        host: 'localhost',
        port: 8761,
        servicePath: '/eureka/apps/',
    },
});

module.exports = client;