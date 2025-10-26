-- MySQL dump 10.13  Distrib 5.7.31, for Linux (x86_64)
--
-- Host: localhost    Database: cl3877167
-- ------------------------------------------------------
-- Server version	5.7.31

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `cl3877167`
--

/*!40000 DROP DATABASE IF EXISTS `cl3877167`*/;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `cl3877167` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;

USE `cl3877167`;

--
-- Table structure for table `config`
--

DROP TABLE IF EXISTS `config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '配置参数名称',
  `value` varchar(100) DEFAULT NULL COMMENT '配置参数值',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8 COMMENT='配置文件';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `config`
--

LOCK TABLES `config` WRITE;
/*!40000 ALTER TABLE `config` DISABLE KEYS */;
INSERT INTO `config` VALUES (1,'swiper1','file/swiperPicture1.jpg'),(2,'swiper2','file/swiperPicture2.jpg'),(3,'swiper3','file/swiperPicture3.jpg');
/*!40000 ALTER TABLE `config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `dingdanwancheng`
--

DROP TABLE IF EXISTS `dingdanwancheng`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `dingdanwancheng` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `zulinbianhao` varchar(200) DEFAULT NULL COMMENT '租赁编号',
  `qicaimingcheng` varchar(200) NOT NULL COMMENT '器材名称',
  `zulinjiage` double NOT NULL COMMENT '租赁价格',
  `yajin` double NOT NULL COMMENT '押金',
  `shuliang` double NOT NULL COMMENT '数量',
  `wanchengshijian` datetime DEFAULT NULL COMMENT '完成时间',
  `yonghuzhanghao` varchar(200) DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) DEFAULT NULL COMMENT '用户姓名',
  `shoujihaoma` varchar(200) DEFAULT NULL COMMENT '手机号码',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=117 DEFAULT CHARSET=utf8 COMMENT='订单完成';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `dingdanwancheng`
--

LOCK TABLES `dingdanwancheng` WRITE;
/*!40000 ALTER TABLE `dingdanwancheng` DISABLE KEYS */;
INSERT INTO `dingdanwancheng` VALUES (111,'2023-12-04 11:31:46','租赁编号1','器材名称1',1,1,1,'2023-12-04 19:31:46','用户账号1','用户姓名1','手机号码1'),(112,'2023-12-04 11:31:46','租赁编号2','器材名称2',2,2,2,'2023-12-04 19:31:46','用户账号2','用户姓名2','手机号码2'),(113,'2023-12-04 11:31:46','租赁编号3','器材名称3',3,3,3,'2023-12-04 19:31:46','用户账号3','用户姓名3','手机号码3'),(114,'2023-12-04 11:31:46','租赁编号4','器材名称4',4,4,4,'2023-12-04 19:31:46','用户账号4','用户姓名4','手机号码4'),(115,'2023-12-04 11:31:46','租赁编号5','器材名称5',5,5,5,'2023-12-04 19:31:46','用户账号5','用户姓名5','手机号码5'),(116,'2023-12-04 11:31:46','租赁编号6','器材名称6',6,6,6,'2023-12-04 19:31:46','用户账号6','用户姓名6','手机号码6');
/*!40000 ALTER TABLE `dingdanwancheng` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `discussqicaibaike`
--

DROP TABLE IF EXISTS `discussqicaibaike`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `discussqicaibaike` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint(20) NOT NULL COMMENT '关联表id',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `avatarurl` longtext COMMENT '头像',
  `nickname` varchar(200) DEFAULT NULL COMMENT '用户名',
  `content` longtext NOT NULL COMMENT '评论内容',
  `reply` longtext COMMENT '回复内容',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='器材百科评论表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `discussqicaibaike`
--

LOCK TABLES `discussqicaibaike` WRITE;
/*!40000 ALTER TABLE `discussqicaibaike` DISABLE KEYS */;
/*!40000 ALTER TABLE `discussqicaibaike` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `discussqicaizulin`
--

DROP TABLE IF EXISTS `discussqicaizulin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `discussqicaizulin` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint(20) NOT NULL COMMENT '关联表id',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `avatarurl` longtext COMMENT '头像',
  `nickname` varchar(200) DEFAULT NULL COMMENT '用户名',
  `content` longtext NOT NULL COMMENT '评论内容',
  `reply` longtext COMMENT '回复内容',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='器材租赁评论表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `discussqicaizulin`
--

LOCK TABLES `discussqicaizulin` WRITE;
/*!40000 ALTER TABLE `discussqicaizulin` DISABLE KEYS */;
/*!40000 ALTER TABLE `discussqicaizulin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `discusssheyingzuopin`
--

DROP TABLE IF EXISTS `discusssheyingzuopin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `discusssheyingzuopin` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint(20) NOT NULL COMMENT '关联表id',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `avatarurl` longtext COMMENT '头像',
  `nickname` varchar(200) DEFAULT NULL COMMENT '用户名',
  `content` longtext NOT NULL COMMENT '评论内容',
  `reply` longtext COMMENT '回复内容',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='摄影作品评论表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `discusssheyingzuopin`
--

LOCK TABLES `discusssheyingzuopin` WRITE;
/*!40000 ALTER TABLE `discusssheyingzuopin` DISABLE KEYS */;
/*!40000 ALTER TABLE `discusssheyingzuopin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `huishoubaojia`
--

DROP TABLE IF EXISTS `huishoubaojia`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `huishoubaojia` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `qicaimingcheng` varchar(200) NOT NULL COMMENT '器材名称',
  `qicaitupian` longtext COMMENT '器材图片',
  `waiguanchengse` varchar(200) NOT NULL COMMENT '外观成色',
  `youwuchaixiu` varchar(200) NOT NULL COMMENT '有无拆修',
  `jingtoumeiban` varchar(200) NOT NULL COMMENT '镜头霉斑',
  `jingpianmosun` varchar(200) NOT NULL COMMENT '镜片磨损',
  `baojia` double NOT NULL COMMENT '报价',
  `baojiashijian` datetime DEFAULT NULL COMMENT '报价时间',
  `yonghuzhanghao` varchar(200) DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) DEFAULT NULL COMMENT '用户姓名',
  `shoujihaoma` varchar(200) DEFAULT NULL COMMENT '手机号码',
  `sfsh` varchar(200) DEFAULT NULL COMMENT '是否审核',
  `shhf` longtext COMMENT '回复内容',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=147 DEFAULT CHARSET=utf8 COMMENT='回收报价';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `huishoubaojia`
--

LOCK TABLES `huishoubaojia` WRITE;
/*!40000 ALTER TABLE `huishoubaojia` DISABLE KEYS */;
INSERT INTO `huishoubaojia` VALUES (141,'2023-12-04 11:31:46','器材名称1','file/huishoubaojiaQicaitupian1.jpg,file/huishoubaojiaQicaitupian2.jpg,file/huishoubaojiaQicaitupian3.jpg','外观成色1','有无拆修1','镜头霉斑1','镜片磨损1',1,'2023-12-04 19:31:46','用户账号1','用户姓名1','手机号码1','是',''),(142,'2023-12-04 11:31:46','器材名称2','file/huishoubaojiaQicaitupian2.jpg,file/huishoubaojiaQicaitupian3.jpg,file/huishoubaojiaQicaitupian4.jpg','外观成色2','有无拆修2','镜头霉斑2','镜片磨损2',2,'2023-12-04 19:31:46','用户账号2','用户姓名2','手机号码2','是',''),(143,'2023-12-04 11:31:46','器材名称3','file/huishoubaojiaQicaitupian3.jpg,file/huishoubaojiaQicaitupian4.jpg,file/huishoubaojiaQicaitupian5.jpg','外观成色3','有无拆修3','镜头霉斑3','镜片磨损3',3,'2023-12-04 19:31:46','用户账号3','用户姓名3','手机号码3','是',''),(144,'2023-12-04 11:31:46','器材名称4','file/huishoubaojiaQicaitupian4.jpg,file/huishoubaojiaQicaitupian5.jpg,file/huishoubaojiaQicaitupian6.jpg','外观成色4','有无拆修4','镜头霉斑4','镜片磨损4',4,'2023-12-04 19:31:46','用户账号4','用户姓名4','手机号码4','是',''),(145,'2023-12-04 11:31:46','器材名称5','file/huishoubaojiaQicaitupian5.jpg,file/huishoubaojiaQicaitupian6.jpg,file/huishoubaojiaQicaitupian7.jpg','外观成色5','有无拆修5','镜头霉斑5','镜片磨损5',5,'2023-12-04 19:31:46','用户账号5','用户姓名5','手机号码5','是',''),(146,'2023-12-04 11:31:46','器材名称6','file/huishoubaojiaQicaitupian6.jpg,file/huishoubaojiaQicaitupian7.jpg,file/huishoubaojiaQicaitupian8.jpg','外观成色6','有无拆修6','镜头霉斑6','镜片磨损6',6,'2023-12-04 19:31:46','用户账号6','用户姓名6','手机号码6','是','');
/*!40000 ALTER TABLE `huishoubaojia` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `huishouwancheng`
--

DROP TABLE IF EXISTS `huishouwancheng`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `huishouwancheng` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `qicaimingcheng` varchar(200) NOT NULL COMMENT '器材名称',
  `qicaitupian` longtext COMMENT '器材图片',
  `waiguanchengse` varchar(200) NOT NULL COMMENT '外观成色',
  `youwuchaixiu` varchar(200) NOT NULL COMMENT '有无拆修',
  `jingtoumeiban` varchar(200) NOT NULL COMMENT '镜头霉斑',
  `jingpianmosun` varchar(200) NOT NULL COMMENT '镜片磨损',
  `baojia` double NOT NULL COMMENT '报价',
  `shangmenshijian` datetime DEFAULT NULL COMMENT '上门时间',
  `baojiashijian` datetime NOT NULL COMMENT '报价时间',
  `shouhuodizhi` varchar(200) NOT NULL COMMENT '收货地址',
  `yonghuzhanghao` varchar(200) DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) DEFAULT NULL COMMENT '用户姓名',
  `shoujihaoma` varchar(200) DEFAULT NULL COMMENT '手机号码',
  `shouhuoshijian` datetime DEFAULT NULL COMMENT '收货时间',
  `ispay` varchar(200) DEFAULT NULL COMMENT '是否支付',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=167 DEFAULT CHARSET=utf8 COMMENT='回收完成';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `huishouwancheng`
--

LOCK TABLES `huishouwancheng` WRITE;
/*!40000 ALTER TABLE `huishouwancheng` DISABLE KEYS */;
INSERT INTO `huishouwancheng` VALUES (161,'2023-12-04 11:31:46','器材名称1','file/huishouwanchengQicaitupian1.jpg,file/huishouwanchengQicaitupian2.jpg,file/huishouwanchengQicaitupian3.jpg','外观成色1','有无拆修1','镜头霉斑1','镜片磨损1',1,'2023-12-04 19:31:46','2023-12-04 19:31:46','收货地址1','用户账号1','用户姓名1','手机号码1','2023-12-04 19:31:46','未支付'),(162,'2023-12-04 11:31:46','器材名称2','file/huishouwanchengQicaitupian2.jpg,file/huishouwanchengQicaitupian3.jpg,file/huishouwanchengQicaitupian4.jpg','外观成色2','有无拆修2','镜头霉斑2','镜片磨损2',2,'2023-12-04 19:31:46','2023-12-04 19:31:46','收货地址2','用户账号2','用户姓名2','手机号码2','2023-12-04 19:31:46','未支付'),(163,'2023-12-04 11:31:46','器材名称3','file/huishouwanchengQicaitupian3.jpg,file/huishouwanchengQicaitupian4.jpg,file/huishouwanchengQicaitupian5.jpg','外观成色3','有无拆修3','镜头霉斑3','镜片磨损3',3,'2023-12-04 19:31:46','2023-12-04 19:31:46','收货地址3','用户账号3','用户姓名3','手机号码3','2023-12-04 19:31:46','未支付'),(164,'2023-12-04 11:31:46','器材名称4','file/huishouwanchengQicaitupian4.jpg,file/huishouwanchengQicaitupian5.jpg,file/huishouwanchengQicaitupian6.jpg','外观成色4','有无拆修4','镜头霉斑4','镜片磨损4',4,'2023-12-04 19:31:46','2023-12-04 19:31:46','收货地址4','用户账号4','用户姓名4','手机号码4','2023-12-04 19:31:46','未支付'),(165,'2023-12-04 11:31:47','器材名称5','file/huishouwanchengQicaitupian5.jpg,file/huishouwanchengQicaitupian6.jpg,file/huishouwanchengQicaitupian7.jpg','外观成色5','有无拆修5','镜头霉斑5','镜片磨损5',5,'2023-12-04 19:31:47','2023-12-04 19:31:47','收货地址5','用户账号5','用户姓名5','手机号码5','2023-12-04 19:31:47','未支付'),(166,'2023-12-04 11:31:47','器材名称6','file/huishouwanchengQicaitupian6.jpg,file/huishouwanchengQicaitupian7.jpg,file/huishouwanchengQicaitupian8.jpg','外观成色6','有无拆修6','镜头霉斑6','镜片磨损6',6,'2023-12-04 19:31:47','2023-12-04 19:31:47','收货地址6','用户账号6','用户姓名6','手机号码6','2023-12-04 19:31:47','未支付');
/*!40000 ALTER TABLE `huishouwancheng` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `menu`
--

DROP TABLE IF EXISTS `menu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `menu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `menujson` longtext COMMENT '菜单',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COMMENT='菜单';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `menu`
--

LOCK TABLES `menu` WRITE;
/*!40000 ALTER TABLE `menu` DISABLE KEYS */;
INSERT INTO `menu` VALUES (1,'2023-12-04 11:31:47','[{\"backMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-clothes\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"轮播图\",\"menuJump\":\"列表\",\"tableName\":\"config\"},{\"appFrontIcon\":\"cuIcon-send\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"管理员\",\"menuJump\":\"列表\",\"tableName\":\"users\"}],\"fontClass\":\"icon-common46\",\"menu\":\"后台管理\",\"unicode\":\"&#xef3d;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-time\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"用户\",\"menuJump\":\"列表\",\"tableName\":\"yonghu\"}],\"fontClass\":\"icon-user2\",\"menu\":\"用户管理\",\"unicode\":\"&#xef98;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-vip\",\"buttons\":[\"查看\",\"修改\",\"删除\",\"审核\",\"查看评论\"],\"menu\":\"摄影作品\",\"menuJump\":\"列表\",\"tableName\":\"sheyingzuopin\"}],\"fontClass\":\"icon-common32\",\"menu\":\"摄影作品管理\",\"unicode\":\"&#xee66;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-vip\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"查看评论\"],\"menu\":\"器材百科\",\"menuJump\":\"列表\",\"tableName\":\"qicaibaike\"},{\"appFrontIcon\":\"cuIcon-similar\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"器材分类\",\"menuJump\":\"列表\",\"tableName\":\"qicaifenlei\"}],\"fontClass\":\"icon-common19\",\"menu\":\"器材百科管理\",\"unicode\":\"&#xee00;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-paint\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"查看评论\"],\"menu\":\"器材租赁\",\"menuJump\":\"列表\",\"tableName\":\"qicaizulin\"},{\"appFrontIcon\":\"cuIcon-goodsnew\",\"buttons\":[\"查看\",\"修改\",\"删除\",\"支付\",\"订单完成\"],\"menu\":\"租赁车\",\"menuJump\":\"列表\",\"tableName\":\"zulinche\"},{\"appFrontIcon\":\"cuIcon-shop\",\"buttons\":[\"查看\",\"修改\",\"删除\"],\"menu\":\"损坏退回\",\"menuJump\":\"列表\",\"tableName\":\"sunhuaituihui\"},{\"appFrontIcon\":\"cuIcon-wenzi\",\"buttons\":[\"查看\",\"修改\",\"删除\",\"支付\"],\"menu\":\"订单完成\",\"menuJump\":\"列表\",\"tableName\":\"dingdanwancheng\"},{\"appFrontIcon\":\"cuIcon-news\",\"buttons\":[\"查看\",\"修改\",\"删除\",\"审核\"],\"menu\":\"租赁续租\",\"menuJump\":\"列表\",\"tableName\":\"zulinxuzu\"}],\"fontClass\":\"icon-common17\",\"menu\":\"器材租赁管理\",\"unicode\":\"&#xedfe;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-qrcode\",\"buttons\":[\"查看\",\"修改\",\"删除\",\"回收报价\"],\"menu\":\"器材回收\",\"menuJump\":\"列表\",\"tableName\":\"qicaihuishou\"},{\"appFrontIcon\":\"cuIcon-attentionfavor\",\"buttons\":[\"查看\",\"修改\",\"删除\"],\"menu\":\"回收报价\",\"menuJump\":\"列表\",\"tableName\":\"huishoubaojia\"},{\"appFrontIcon\":\"cuIcon-copy\",\"buttons\":[\"查看\",\"修改\",\"删除\",\"回收完成\"],\"menu\":\"上门地址\",\"menuJump\":\"列表\",\"tableName\":\"shangmendizhi\"},{\"appFrontIcon\":\"cuIcon-goodsnew\",\"buttons\":[\"查看\",\"修改\",\"删除\",\"支付\"],\"menu\":\"回收完成\",\"menuJump\":\"列表\",\"tableName\":\"huishouwancheng\"}],\"fontClass\":\"icon-common50\",\"menu\":\"器材回收管理\",\"unicode\":\"&#xef96;\"}],\"frontMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-brand\",\"buttons\":[\"查看\"],\"menu\":\"摄影作品\",\"menuJump\":\"列表\",\"tableName\":\"sheyingzuopin\"}],\"menu\":\"摄影作品管理\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-goods\",\"buttons\":[\"查看\"],\"menu\":\"器材百科\",\"menuJump\":\"列表\",\"tableName\":\"qicaibaike\"}],\"menu\":\"器材百科管理\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-rank\",\"buttons\":[\"查看\",\"租赁\"],\"menu\":\"器材租赁\",\"menuJump\":\"列表\",\"tableName\":\"qicaizulin\"}],\"menu\":\"器材租赁管理\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-goodsnew\",\"buttons\":[\"查看\",\"支付\",\"损坏退回\",\"租赁续租\"],\"menu\":\"租赁车\",\"menuJump\":\"列表\",\"tableName\":\"zulinche\"}],\"menu\":\"租赁车\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-keyboard\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"器材回收\",\"menuJump\":\"列表\",\"tableName\":\"qicaihuishou\"}],\"menu\":\"器材回收管理\"}],\"hasBackLogin\":\"是\",\"hasBackRegister\":\"否\",\"hasFrontLogin\":\"否\",\"hasFrontRegister\":\"否\",\"roleName\":\"管理员\",\"tableName\":\"users\"},{\"backMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-vip\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"查看评论\"],\"menu\":\"摄影作品\",\"menuJump\":\"列表\",\"tableName\":\"sheyingzuopin\"}],\"fontClass\":\"icon-common32\",\"menu\":\"摄影作品管理\",\"unicode\":\"&#xee66;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-full\",\"buttons\":[\"查看\"],\"menu\":\"我的收藏\",\"menuJump\":\"1\",\"tableName\":\"storeup\"}],\"fontClass\":\"icon-common5\",\"menu\":\"我的收藏管理\",\"unicode\":\"&#xedae;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-shop\",\"buttons\":[\"查看\"],\"menu\":\"损坏退回\",\"menuJump\":\"列表\",\"tableName\":\"sunhuaituihui\"},{\"appFrontIcon\":\"cuIcon-wenzi\",\"buttons\":[\"查看\"],\"menu\":\"订单完成\",\"menuJump\":\"列表\",\"tableName\":\"dingdanwancheng\"},{\"appFrontIcon\":\"cuIcon-news\",\"buttons\":[\"查看\",\"支付\"],\"menu\":\"租赁续租\",\"menuJump\":\"列表\",\"tableName\":\"zulinxuzu\"}],\"fontClass\":\"icon-common17\",\"menu\":\"器材租赁管理\",\"unicode\":\"&#xedfe;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-attentionfavor\",\"buttons\":[\"查看\",\"审核\",\"地址填写\"],\"menu\":\"回收报价\",\"menuJump\":\"列表\",\"tableName\":\"huishoubaojia\"},{\"appFrontIcon\":\"cuIcon-copy\",\"buttons\":[\"查看\"],\"menu\":\"上门地址\",\"menuJump\":\"列表\",\"tableName\":\"shangmendizhi\"},{\"appFrontIcon\":\"cuIcon-goodsnew\",\"buttons\":[\"查看\"],\"menu\":\"回收完成\",\"menuJump\":\"列表\",\"tableName\":\"huishouwancheng\"}],\"fontClass\":\"icon-common50\",\"menu\":\"器材回收管理\",\"unicode\":\"&#xef96;\"}],\"frontMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-brand\",\"buttons\":[\"查看\"],\"menu\":\"摄影作品\",\"menuJump\":\"列表\",\"tableName\":\"sheyingzuopin\"}],\"menu\":\"摄影作品管理\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-goods\",\"buttons\":[\"查看\"],\"menu\":\"器材百科\",\"menuJump\":\"列表\",\"tableName\":\"qicaibaike\"}],\"menu\":\"器材百科管理\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-rank\",\"buttons\":[\"查看\",\"租赁\"],\"menu\":\"器材租赁\",\"menuJump\":\"列表\",\"tableName\":\"qicaizulin\"}],\"menu\":\"器材租赁管理\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-goodsnew\",\"buttons\":[\"查看\",\"支付\",\"损坏退回\",\"租赁续租\"],\"menu\":\"租赁车\",\"menuJump\":\"列表\",\"tableName\":\"zulinche\"}],\"menu\":\"租赁车\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-keyboard\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"器材回收\",\"menuJump\":\"列表\",\"tableName\":\"qicaihuishou\"}],\"menu\":\"器材回收管理\"}],\"hasBackLogin\":\"否\",\"hasBackRegister\":\"否\",\"hasFrontLogin\":\"是\",\"hasFrontRegister\":\"是\",\"roleName\":\"用户\",\"tableName\":\"yonghu\"}]');
/*!40000 ALTER TABLE `menu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qicaibaike`
--

DROP TABLE IF EXISTS `qicaibaike`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `qicaibaike` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `qicaimingcheng` varchar(200) NOT NULL COMMENT '器材名称',
  `tupian` longtext COMMENT '图片',
  `qicaifenlei` varchar(200) NOT NULL COMMENT '器材分类',
  `qicaicanshu` longtext COMMENT '器材参数',
  `pinpai` varchar(200) NOT NULL COMMENT '品牌',
  `xinghao` varchar(200) NOT NULL COMMENT '型号',
  `qicaixiangqing` longtext COMMENT '器材详情',
  `storeupnum` int(11) DEFAULT NULL COMMENT '收藏数量',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=67 DEFAULT CHARSET=utf8 COMMENT='器材百科';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qicaibaike`
--

LOCK TABLES `qicaibaike` WRITE;
/*!40000 ALTER TABLE `qicaibaike` DISABLE KEYS */;
INSERT INTO `qicaibaike` VALUES (61,'2023-12-04 11:31:46','器材名称1','file/qicaibaikeTupian1.jpg,file/qicaibaikeTupian2.jpg,file/qicaibaikeTupian3.jpg','器材分类1','器材参数1','品牌1','型号1','器材详情1',1),(62,'2023-12-04 11:31:46','器材名称2','file/qicaibaikeTupian2.jpg,file/qicaibaikeTupian3.jpg,file/qicaibaikeTupian4.jpg','器材分类2','器材参数2','品牌2','型号2','器材详情2',2),(63,'2023-12-04 11:31:46','器材名称3','file/qicaibaikeTupian3.jpg,file/qicaibaikeTupian4.jpg,file/qicaibaikeTupian5.jpg','器材分类3','器材参数3','品牌3','型号3','器材详情3',3),(64,'2023-12-04 11:31:46','器材名称4','file/qicaibaikeTupian4.jpg,file/qicaibaikeTupian5.jpg,file/qicaibaikeTupian6.jpg','器材分类4','器材参数4','品牌4','型号4','器材详情4',4),(65,'2023-12-04 11:31:46','器材名称5','file/qicaibaikeTupian5.jpg,file/qicaibaikeTupian6.jpg,file/qicaibaikeTupian7.jpg','器材分类5','器材参数5','品牌5','型号5','器材详情5',5),(66,'2023-12-04 11:31:46','器材名称6','file/qicaibaikeTupian6.jpg,file/qicaibaikeTupian7.jpg,file/qicaibaikeTupian8.jpg','器材分类6','器材参数6','品牌6','型号6','器材详情6',6);
/*!40000 ALTER TABLE `qicaibaike` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qicaifenlei`
--

DROP TABLE IF EXISTS `qicaifenlei`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `qicaifenlei` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `qicaifenlei` varchar(200) DEFAULT NULL COMMENT '器材分类',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=77 DEFAULT CHARSET=utf8 COMMENT='器材分类';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qicaifenlei`
--

LOCK TABLES `qicaifenlei` WRITE;
/*!40000 ALTER TABLE `qicaifenlei` DISABLE KEYS */;
INSERT INTO `qicaifenlei` VALUES (71,'2023-12-04 11:31:46','器材分类1'),(72,'2023-12-04 11:31:46','器材分类2'),(73,'2023-12-04 11:31:46','器材分类3'),(74,'2023-12-04 11:31:46','器材分类4'),(75,'2023-12-04 11:31:46','器材分类5'),(76,'2023-12-04 11:31:46','器材分类6');
/*!40000 ALTER TABLE `qicaifenlei` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qicaihuishou`
--

DROP TABLE IF EXISTS `qicaihuishou`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `qicaihuishou` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `qicaimingcheng` varchar(200) NOT NULL COMMENT '器材名称',
  `qicaitupian` longtext COMMENT '器材图片',
  `waiguanchengse` varchar(200) NOT NULL COMMENT '外观成色',
  `peijianshifouqiquan` varchar(200) NOT NULL COMMENT '配件是否齐全',
  `youwuchaixiu` varchar(200) NOT NULL COMMENT '有无拆修',
  `jingtoumeiban` varchar(200) NOT NULL COMMENT '镜头霉斑',
  `jingpianmosun` varchar(200) NOT NULL COMMENT '镜片磨损',
  `gongnengqingkuang` longtext COMMENT '功能情况',
  `tijiaoshijian` datetime DEFAULT NULL COMMENT '提交时间',
  `yonghuzhanghao` varchar(200) DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) DEFAULT NULL COMMENT '用户姓名',
  `shoujihaoma` varchar(200) DEFAULT NULL COMMENT '手机号码',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=137 DEFAULT CHARSET=utf8 COMMENT='器材回收';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qicaihuishou`
--

LOCK TABLES `qicaihuishou` WRITE;
/*!40000 ALTER TABLE `qicaihuishou` DISABLE KEYS */;
INSERT INTO `qicaihuishou` VALUES (131,'2023-12-04 11:31:46','器材名称1','file/qicaihuishouQicaitupian1.jpg,file/qicaihuishouQicaitupian2.jpg,file/qicaihuishouQicaitupian3.jpg','外观成色1','配件是否齐全1','有无拆修1','镜头霉斑1','镜片磨损1','功能情况1','2023-12-04 19:31:46','用户账号1','用户姓名1','手机号码1',1),(132,'2023-12-04 11:31:46','器材名称2','file/qicaihuishouQicaitupian2.jpg,file/qicaihuishouQicaitupian3.jpg,file/qicaihuishouQicaitupian4.jpg','外观成色2','配件是否齐全2','有无拆修2','镜头霉斑2','镜片磨损2','功能情况2','2023-12-04 19:31:46','用户账号2','用户姓名2','手机号码2',2),(133,'2023-12-04 11:31:46','器材名称3','file/qicaihuishouQicaitupian3.jpg,file/qicaihuishouQicaitupian4.jpg,file/qicaihuishouQicaitupian5.jpg','外观成色3','配件是否齐全3','有无拆修3','镜头霉斑3','镜片磨损3','功能情况3','2023-12-04 19:31:46','用户账号3','用户姓名3','手机号码3',3),(134,'2023-12-04 11:31:46','器材名称4','file/qicaihuishouQicaitupian4.jpg,file/qicaihuishouQicaitupian5.jpg,file/qicaihuishouQicaitupian6.jpg','外观成色4','配件是否齐全4','有无拆修4','镜头霉斑4','镜片磨损4','功能情况4','2023-12-04 19:31:46','用户账号4','用户姓名4','手机号码4',4),(135,'2023-12-04 11:31:46','器材名称5','file/qicaihuishouQicaitupian5.jpg,file/qicaihuishouQicaitupian6.jpg,file/qicaihuishouQicaitupian7.jpg','外观成色5','配件是否齐全5','有无拆修5','镜头霉斑5','镜片磨损5','功能情况5','2023-12-04 19:31:46','用户账号5','用户姓名5','手机号码5',5),(136,'2023-12-04 11:31:46','器材名称6','file/qicaihuishouQicaitupian6.jpg,file/qicaihuishouQicaitupian7.jpg,file/qicaihuishouQicaitupian8.jpg','外观成色6','配件是否齐全6','有无拆修6','镜头霉斑6','镜片磨损6','功能情况6','2023-12-04 19:31:46','用户账号6','用户姓名6','手机号码6',6);
/*!40000 ALTER TABLE `qicaihuishou` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qicaizulin`
--

DROP TABLE IF EXISTS `qicaizulin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `qicaizulin` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `qicaimingcheng` varchar(200) NOT NULL COMMENT '器材名称',
  `tupian` longtext COMMENT '图片',
  `qicaifenlei` varchar(200) NOT NULL COMMENT '器材分类',
  `zulinjiage` double NOT NULL COMMENT '租赁价格/天',
  `yajin` double NOT NULL COMMENT '押金',
  `shuliang` double NOT NULL COMMENT '数量',
  `pinpai` varchar(200) NOT NULL COMMENT '品牌',
  `xinghao` varchar(200) NOT NULL COMMENT '型号',
  `qicaicanshu` longtext COMMENT '器材参数',
  `zulinxuzhi` longtext COMMENT '租赁须知',
  `qicaixiangqing` longtext COMMENT '器材详情',
  `storeupnum` int(11) DEFAULT NULL COMMENT '收藏数量',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=87 DEFAULT CHARSET=utf8 COMMENT='器材租赁';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qicaizulin`
--

LOCK TABLES `qicaizulin` WRITE;
/*!40000 ALTER TABLE `qicaizulin` DISABLE KEYS */;
INSERT INTO `qicaizulin` VALUES (81,'2023-12-04 11:31:46','器材名称1','file/qicaizulinTupian1.jpg,file/qicaizulinTupian2.jpg,file/qicaizulinTupian3.jpg','器材分类1',1,1,1,'品牌1','型号1','器材参数1','租赁须知1','器材详情1',1),(82,'2023-12-04 11:31:46','器材名称2','file/qicaizulinTupian2.jpg,file/qicaizulinTupian3.jpg,file/qicaizulinTupian4.jpg','器材分类2',2,2,2,'品牌2','型号2','器材参数2','租赁须知2','器材详情2',2),(83,'2023-12-04 11:31:46','器材名称3','file/qicaizulinTupian3.jpg,file/qicaizulinTupian4.jpg,file/qicaizulinTupian5.jpg','器材分类3',3,3,3,'品牌3','型号3','器材参数3','租赁须知3','器材详情3',3),(84,'2023-12-04 11:31:46','器材名称4','file/qicaizulinTupian4.jpg,file/qicaizulinTupian5.jpg,file/qicaizulinTupian6.jpg','器材分类4',4,4,4,'品牌4','型号4','器材参数4','租赁须知4','器材详情4',4),(85,'2023-12-04 11:31:46','器材名称5','file/qicaizulinTupian5.jpg,file/qicaizulinTupian6.jpg,file/qicaizulinTupian7.jpg','器材分类5',5,5,5,'品牌5','型号5','器材参数5','租赁须知5','器材详情5',5),(86,'2023-12-04 11:31:46','器材名称6','file/qicaizulinTupian6.jpg,file/qicaizulinTupian7.jpg,file/qicaizulinTupian8.jpg','器材分类6',6,6,6,'品牌6','型号6','器材参数6','租赁须知6','器材详情6',6);
/*!40000 ALTER TABLE `qicaizulin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shangmendizhi`
--

DROP TABLE IF EXISTS `shangmendizhi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `shangmendizhi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `qicaimingcheng` varchar(200) NOT NULL COMMENT '器材名称',
  `qicaitupian` longtext COMMENT '器材图片',
  `waiguanchengse` varchar(200) NOT NULL COMMENT '外观成色',
  `youwuchaixiu` varchar(200) NOT NULL COMMENT '有无拆修',
  `jingtoumeiban` varchar(200) NOT NULL COMMENT '镜头霉斑',
  `jingpianmosun` varchar(200) NOT NULL COMMENT '镜片磨损',
  `baojia` double NOT NULL COMMENT '报价',
  `shangmenshijian` datetime DEFAULT NULL COMMENT '上门时间',
  `baojiashijian` datetime NOT NULL COMMENT '报价时间',
  `shouhuodizhi` varchar(200) NOT NULL COMMENT '收货地址',
  `dingdanzhuangtai` varchar(200) DEFAULT NULL COMMENT '订单状态',
  `yonghuzhanghao` varchar(200) DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) DEFAULT NULL COMMENT '用户姓名',
  `shoujihaoma` varchar(200) DEFAULT NULL COMMENT '手机号码',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=157 DEFAULT CHARSET=utf8 COMMENT='上门地址';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shangmendizhi`
--

LOCK TABLES `shangmendizhi` WRITE;
/*!40000 ALTER TABLE `shangmendizhi` DISABLE KEYS */;
INSERT INTO `shangmendizhi` VALUES (151,'2023-12-04 11:31:46','器材名称1','file/shangmendizhiQicaitupian1.jpg,file/shangmendizhiQicaitupian2.jpg,file/shangmendizhiQicaitupian3.jpg','外观成色1','有无拆修1','镜头霉斑1','镜片磨损1',1,'2023-12-04 19:31:46','2023-12-04 19:31:46','收货地址1','已完成','用户账号1','用户姓名1','手机号码1'),(152,'2023-12-04 11:31:46','器材名称2','file/shangmendizhiQicaitupian2.jpg,file/shangmendizhiQicaitupian3.jpg,file/shangmendizhiQicaitupian4.jpg','外观成色2','有无拆修2','镜头霉斑2','镜片磨损2',2,'2023-12-04 19:31:46','2023-12-04 19:31:46','收货地址2','已完成','用户账号2','用户姓名2','手机号码2'),(153,'2023-12-04 11:31:46','器材名称3','file/shangmendizhiQicaitupian3.jpg,file/shangmendizhiQicaitupian4.jpg,file/shangmendizhiQicaitupian5.jpg','外观成色3','有无拆修3','镜头霉斑3','镜片磨损3',3,'2023-12-04 19:31:46','2023-12-04 19:31:46','收货地址3','已完成','用户账号3','用户姓名3','手机号码3'),(154,'2023-12-04 11:31:46','器材名称4','file/shangmendizhiQicaitupian4.jpg,file/shangmendizhiQicaitupian5.jpg,file/shangmendizhiQicaitupian6.jpg','外观成色4','有无拆修4','镜头霉斑4','镜片磨损4',4,'2023-12-04 19:31:46','2023-12-04 19:31:46','收货地址4','已完成','用户账号4','用户姓名4','手机号码4'),(155,'2023-12-04 11:31:46','器材名称5','file/shangmendizhiQicaitupian5.jpg,file/shangmendizhiQicaitupian6.jpg,file/shangmendizhiQicaitupian7.jpg','外观成色5','有无拆修5','镜头霉斑5','镜片磨损5',5,'2023-12-04 19:31:46','2023-12-04 19:31:46','收货地址5','已完成','用户账号5','用户姓名5','手机号码5'),(156,'2023-12-04 11:31:46','器材名称6','file/shangmendizhiQicaitupian6.jpg,file/shangmendizhiQicaitupian7.jpg,file/shangmendizhiQicaitupian8.jpg','外观成色6','有无拆修6','镜头霉斑6','镜片磨损6',6,'2023-12-04 19:31:46','2023-12-04 19:31:46','收货地址6','已完成','用户账号6','用户姓名6','手机号码6');
/*!40000 ALTER TABLE `shangmendizhi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sheyingzuopin`
--

DROP TABLE IF EXISTS `sheyingzuopin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sheyingzuopin` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `sheyingmingcheng` varchar(200) NOT NULL COMMENT '摄影名称',
  `sheyingjianjie` longtext COMMENT '摄影简介',
  `fengmian` longtext COMMENT '封面',
  `sheyingzuopin` longtext NOT NULL COMMENT '摄影作品',
  `fabushijian` datetime DEFAULT NULL COMMENT '发布时间',
  `yonghuzhanghao` varchar(200) DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) DEFAULT NULL COMMENT '用户姓名',
  `sfsh` varchar(200) DEFAULT NULL COMMENT '是否审核',
  `shhf` longtext COMMENT '回复内容',
  `thumbsupnum` int(11) DEFAULT NULL COMMENT '赞',
  `crazilynum` int(11) DEFAULT NULL COMMENT '踩',
  `storeupnum` int(11) DEFAULT NULL COMMENT '收藏数量',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=47 DEFAULT CHARSET=utf8 COMMENT='摄影作品';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sheyingzuopin`
--

LOCK TABLES `sheyingzuopin` WRITE;
/*!40000 ALTER TABLE `sheyingzuopin` DISABLE KEYS */;
INSERT INTO `sheyingzuopin` VALUES (41,'2023-12-04 11:31:46','摄影名称1','摄影简介1','file/sheyingzuopinFengmian1.jpg,file/sheyingzuopinFengmian2.jpg,file/sheyingzuopinFengmian3.jpg','摄影作品1','2023-12-04 19:31:46','用户账号1','用户姓名1','是','',1,1,1),(42,'2023-12-04 11:31:46','摄影名称2','摄影简介2','file/sheyingzuopinFengmian2.jpg,file/sheyingzuopinFengmian3.jpg,file/sheyingzuopinFengmian4.jpg','摄影作品2','2023-12-04 19:31:46','用户账号2','用户姓名2','是','',2,2,2),(43,'2023-12-04 11:31:46','摄影名称3','摄影简介3','file/sheyingzuopinFengmian3.jpg,file/sheyingzuopinFengmian4.jpg,file/sheyingzuopinFengmian5.jpg','摄影作品3','2023-12-04 19:31:46','用户账号3','用户姓名3','是','',3,3,3),(44,'2023-12-04 11:31:46','摄影名称4','摄影简介4','file/sheyingzuopinFengmian4.jpg,file/sheyingzuopinFengmian5.jpg,file/sheyingzuopinFengmian6.jpg','摄影作品4','2023-12-04 19:31:46','用户账号4','用户姓名4','是','',4,4,4),(45,'2023-12-04 11:31:46','摄影名称5','摄影简介5','file/sheyingzuopinFengmian5.jpg,file/sheyingzuopinFengmian6.jpg,file/sheyingzuopinFengmian7.jpg','摄影作品5','2023-12-04 19:31:46','用户账号5','用户姓名5','是','',5,5,5),(46,'2023-12-04 11:31:46','摄影名称6','摄影简介6','file/sheyingzuopinFengmian6.jpg,file/sheyingzuopinFengmian7.jpg,file/sheyingzuopinFengmian8.jpg','摄影作品6','2023-12-04 19:31:46','用户账号6','用户姓名6','是','',6,6,6);
/*!40000 ALTER TABLE `sheyingzuopin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `storeup`
--

DROP TABLE IF EXISTS `storeup`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `storeup` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint(20) DEFAULT NULL COMMENT 'refid',
  `tablename` varchar(200) DEFAULT NULL COMMENT '表名',
  `name` varchar(200) NOT NULL COMMENT '名称',
  `picture` longtext NOT NULL COMMENT '图片',
  `type` varchar(200) DEFAULT NULL COMMENT '类型(1:收藏,21:赞,22:踩,31:竞拍参与,41:关注)',
  `inteltype` varchar(200) DEFAULT NULL COMMENT '推荐类型',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='我的收藏';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `storeup`
--

LOCK TABLES `storeup` WRITE;
/*!40000 ALTER TABLE `storeup` DISABLE KEYS */;
/*!40000 ALTER TABLE `storeup` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sunhuaituihui`
--

DROP TABLE IF EXISTS `sunhuaituihui`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sunhuaituihui` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `zulinbianhao` varchar(200) DEFAULT NULL COMMENT '租赁编号',
  `qicaimingcheng` varchar(200) NOT NULL COMMENT '器材名称',
  `zulinjiage` double NOT NULL COMMENT '租赁价格',
  `yajin` double NOT NULL COMMENT '押金',
  `shuliang` double NOT NULL COMMENT '数量',
  `sunhuaixiangqing` longtext COMMENT '损坏详情',
  `tuihuishijian` datetime DEFAULT NULL COMMENT '退回时间',
  `yonghuzhanghao` varchar(200) DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) DEFAULT NULL COMMENT '用户姓名',
  `shoujihaoma` varchar(200) DEFAULT NULL COMMENT '手机号码',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=107 DEFAULT CHARSET=utf8 COMMENT='损坏退回';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sunhuaituihui`
--

LOCK TABLES `sunhuaituihui` WRITE;
/*!40000 ALTER TABLE `sunhuaituihui` DISABLE KEYS */;
INSERT INTO `sunhuaituihui` VALUES (101,'2023-12-04 11:31:46','租赁编号1','器材名称1',1,1,1,'损坏详情1','2023-12-04 19:31:46','用户账号1','用户姓名1','手机号码1'),(102,'2023-12-04 11:31:46','租赁编号2','器材名称2',2,2,2,'损坏详情2','2023-12-04 19:31:46','用户账号2','用户姓名2','手机号码2'),(103,'2023-12-04 11:31:46','租赁编号3','器材名称3',3,3,3,'损坏详情3','2023-12-04 19:31:46','用户账号3','用户姓名3','手机号码3'),(104,'2023-12-04 11:31:46','租赁编号4','器材名称4',4,4,4,'损坏详情4','2023-12-04 19:31:46','用户账号4','用户姓名4','手机号码4'),(105,'2023-12-04 11:31:46','租赁编号5','器材名称5',5,5,5,'损坏详情5','2023-12-04 19:31:46','用户账号5','用户姓名5','手机号码5'),(106,'2023-12-04 11:31:46','租赁编号6','器材名称6',6,6,6,'损坏详情6','2023-12-04 19:31:46','用户账号6','用户姓名6','手机号码6');
/*!40000 ALTER TABLE `sunhuaituihui` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `token`
--

DROP TABLE IF EXISTS `token`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `token` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `username` varchar(100) NOT NULL COMMENT '用户名',
  `tablename` varchar(100) DEFAULT NULL COMMENT '表名',
  `role` varchar(100) DEFAULT NULL COMMENT '角色',
  `token` varchar(200) NOT NULL COMMENT '密码',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  `expiratedtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '过期时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COMMENT='token表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `token`
--

LOCK TABLES `token` WRITE;
/*!40000 ALTER TABLE `token` DISABLE KEYS */;
INSERT INTO `token` VALUES (1,31,'用户账号1','yonghu','用户','xs5kda64gloxien0o5a861u8mbzcd0z4','2023-12-04 11:48:59','2023-12-04 12:48:59');
/*!40000 ALTER TABLE `token` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `users` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) NOT NULL COMMENT '用户名',
  `password` varchar(200) NOT NULL COMMENT '密码',
  `role` varchar(200) DEFAULT NULL COMMENT '角色',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COMMENT='管理员';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'2023-12-04 11:31:47','admin','admin','管理员');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `yonghu`
--

DROP TABLE IF EXISTS `yonghu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `yonghu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yonghuzhanghao` varchar(200) NOT NULL COMMENT '用户账号',
  `yonghumima` varchar(200) NOT NULL COMMENT '用户密码',
  `yonghuxingming` varchar(200) NOT NULL COMMENT '用户姓名',
  `touxiang` longtext COMMENT '头像',
  `xingbie` varchar(200) DEFAULT NULL COMMENT '性别',
  `shoujihaoma` varchar(200) DEFAULT NULL COMMENT '手机号码',
  PRIMARY KEY (`id`),
  UNIQUE KEY `yonghuzhanghao` (`yonghuzhanghao`)
) ENGINE=InnoDB AUTO_INCREMENT=37 DEFAULT CHARSET=utf8 COMMENT='用户';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `yonghu`
--

LOCK TABLES `yonghu` WRITE;
/*!40000 ALTER TABLE `yonghu` DISABLE KEYS */;
INSERT INTO `yonghu` VALUES (31,'2023-12-04 11:31:46','用户账号1','123456','用户姓名1','file/yonghuTouxiang1.jpg','男','19819881111'),(32,'2023-12-04 11:31:46','用户账号2','123456','用户姓名2','file/yonghuTouxiang2.jpg','男','19819881112'),(33,'2023-12-04 11:31:46','用户账号3','123456','用户姓名3','file/yonghuTouxiang3.jpg','男','19819881113'),(34,'2023-12-04 11:31:46','用户账号4','123456','用户姓名4','file/yonghuTouxiang4.jpg','男','19819881114'),(35,'2023-12-04 11:31:46','用户账号5','123456','用户姓名5','file/yonghuTouxiang5.jpg','男','19819881115'),(36,'2023-12-04 11:31:46','用户账号6','123456','用户姓名6','file/yonghuTouxiang6.jpg','男','19819881116');
/*!40000 ALTER TABLE `yonghu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zulinche`
--

DROP TABLE IF EXISTS `zulinche`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zulinche` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `zulinbianhao` varchar(200) DEFAULT NULL COMMENT '租赁编号',
  `qicaimingcheng` varchar(200) NOT NULL COMMENT '器材名称',
  `zulinjiage` double NOT NULL COMMENT '租赁价格/天',
  `yajin` double NOT NULL COMMENT '押金',
  `shuliang` double NOT NULL COMMENT '数量',
  `zulintianshu` double NOT NULL COMMENT '租赁天数',
  `zongjine` double DEFAULT NULL COMMENT '总金额',
  `zulinshijian` datetime DEFAULT NULL COMMENT '租赁时间',
  `yonghuzhanghao` varchar(200) DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) DEFAULT NULL COMMENT '用户姓名',
  `shoujihaoma` varchar(200) DEFAULT NULL COMMENT '手机号码',
  `ispay` varchar(200) DEFAULT NULL COMMENT '是否支付',
  `zulinzhuangtai` varchar(200) DEFAULT NULL COMMENT '租赁状态',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  PRIMARY KEY (`id`),
  UNIQUE KEY `zulinbianhao` (`zulinbianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=97 DEFAULT CHARSET=utf8 COMMENT='租赁车';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zulinche`
--

LOCK TABLES `zulinche` WRITE;
/*!40000 ALTER TABLE `zulinche` DISABLE KEYS */;
INSERT INTO `zulinche` VALUES (91,'2023-12-04 11:31:46','1111111111','器材名称1',1,1,1,1,1,'2023-12-04 19:31:46','用户账号1','用户姓名1','手机号码1','未支付','退租',1),(92,'2023-12-04 11:31:46','2222222222','器材名称2',2,2,2,2,2,'2023-12-04 19:31:46','用户账号2','用户姓名2','手机号码2','未支付','退租',2),(93,'2023-12-04 11:31:46','3333333333','器材名称3',3,3,3,3,3,'2023-12-04 19:31:46','用户账号3','用户姓名3','手机号码3','未支付','退租',3),(94,'2023-12-04 11:31:46','4444444444','器材名称4',4,4,4,4,4,'2023-12-04 19:31:46','用户账号4','用户姓名4','手机号码4','未支付','退租',4),(95,'2023-12-04 11:31:46','5555555555','器材名称5',5,5,5,5,5,'2023-12-04 19:31:46','用户账号5','用户姓名5','手机号码5','未支付','退租',5),(96,'2023-12-04 11:31:46','6666666666','器材名称6',6,6,6,6,6,'2023-12-04 19:31:46','用户账号6','用户姓名6','手机号码6','未支付','退租',6);
/*!40000 ALTER TABLE `zulinche` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zulinxuzu`
--

DROP TABLE IF EXISTS `zulinxuzu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zulinxuzu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `xuzubianhao` varchar(200) DEFAULT NULL COMMENT '续租编号',
  `qicaimingcheng` varchar(200) NOT NULL COMMENT '器材名称',
  `zulinjiage` double NOT NULL COMMENT '租赁价格',
  `yajin` double NOT NULL COMMENT '押金',
  `shuliang` double NOT NULL COMMENT '数量',
  `zulintianshu` int(11) DEFAULT NULL COMMENT '租赁天数',
  `xuzutianshu` int(11) NOT NULL COMMENT '续租天数',
  `xuzujine` double DEFAULT NULL COMMENT '续租金额',
  `shenqingshijian` datetime DEFAULT NULL COMMENT '申请时间',
  `yonghuzhanghao` varchar(200) DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) DEFAULT NULL COMMENT '用户姓名',
  `shoujihaoma` varchar(200) DEFAULT NULL COMMENT '手机号码',
  `sfsh` varchar(200) DEFAULT NULL COMMENT '是否审核',
  `shhf` longtext COMMENT '回复内容',
  `ispay` varchar(200) DEFAULT NULL COMMENT '是否支付',
  PRIMARY KEY (`id`),
  UNIQUE KEY `xuzubianhao` (`xuzubianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=127 DEFAULT CHARSET=utf8 COMMENT='租赁续租';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zulinxuzu`
--

LOCK TABLES `zulinxuzu` WRITE;
/*!40000 ALTER TABLE `zulinxuzu` DISABLE KEYS */;
INSERT INTO `zulinxuzu` VALUES (121,'2023-12-04 11:31:46','1111111111','器材名称1',1,1,1,1,1,1,'2023-12-04 19:31:46','用户账号1','用户姓名1','手机号码1','是','','未支付'),(122,'2023-12-04 11:31:46','2222222222','器材名称2',2,2,2,2,2,2,'2023-12-04 19:31:46','用户账号2','用户姓名2','手机号码2','是','','未支付'),(123,'2023-12-04 11:31:46','3333333333','器材名称3',3,3,3,3,3,3,'2023-12-04 19:31:46','用户账号3','用户姓名3','手机号码3','是','','未支付'),(124,'2023-12-04 11:31:46','4444444444','器材名称4',4,4,4,4,4,4,'2023-12-04 19:31:46','用户账号4','用户姓名4','手机号码4','是','','未支付'),(125,'2023-12-04 11:31:46','5555555555','器材名称5',5,5,5,5,5,5,'2023-12-04 19:31:46','用户账号5','用户姓名5','手机号码5','是','','未支付'),(126,'2023-12-04 11:31:46','6666666666','器材名称6',6,6,6,6,6,6,'2023-12-04 19:31:46','用户账号6','用户姓名6','手机号码6','是','','未支付');
/*!40000 ALTER TABLE `zulinxuzu` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2023-12-04 20:46:56
