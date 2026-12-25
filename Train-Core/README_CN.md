# 版本说明

基于Jhipster 6.10.1版本构建，Spring boot 2.2.7.RELEASE、Spring Cloud Hoxton.SR4

# 使用说明

- 克隆本项目到本地

```
git clone http://gitlab.ilive.com:1080/ilive/train-core.git
```

- 根据新的服务名称替换项目

脚本会根据提供的服务名称，更换目录结构及替换train-core字符串，并重新初始化git, 端口请自行修改

```
# 进入项目根目录
cd train-core

# 给shell脚本添加执行权限
chmod +x shell.sh

# 使用新的项目名称替换项目，参数1：test 表示为新的服务名称，参数2：8090 表示服务端口，执行后需要确认
./shell.sh test 8070

```

# 修改说明

jhipster脚手架修改化修改可查阅: [参考文档](http://note.youdao.com/s/IsA4LmtF)
修改后的压缩文件已上传到 doc目录

# 规范说明

# 集成 Fenix

https://blinkfox.github.io/fenix/#/
https://github.com/blinkfox/fenix/
