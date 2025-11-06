/*
 Navicat Premium Data Transfer

 Source Server         : lenan
 Source Server Type    : MySQL
 Source Server Version : 80025
 Source Host           : localhost:3306
 Source Schema         : springbootx9rzc

 Target Server Type    : MySQL
 Target Server Version : 80025
 File Encoding         : 65001

 Date: 11/06/2025 19:04:19
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for caipindingdan
-- ----------------------------
DROP TABLE IF EXISTS `caipindingdan`;
CREATE TABLE `caipindingdan`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `dingdanbianhao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '订单编号',
  `caipinmingcheng` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '菜品名称',
  `caipinleixing` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '菜品类型',
  `jiage` int NULL DEFAULT NULL COMMENT '价格',
  `shuliang` int NULL DEFAULT NULL COMMENT '数量',
  `jine` int NULL DEFAULT NULL COMMENT '金额',
  `goumaishijian` datetime(0) NULL DEFAULT NULL COMMENT '购买时间',
  `beizhu` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  `zhanghao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `sfsh` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '否' COMMENT '是否审核',
  `shhf` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '审核回复',
  `ispay` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '未支付' COMMENT '是否支付',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `dingdanbianhao`(`dingdanbianhao`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1618644707597 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '菜品订单' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of caipindingdan
-- ----------------------------
INSERT INTO `caipindingdan` VALUES (51, '2021-04-17 15:16:05', '订单编号1', '菜品名称1', '菜品类型1', 1, 1, 1, '2021-04-17 15:16:05', '备注1', '账号1', '姓名1', '是', '', '未支付');
INSERT INTO `caipindingdan` VALUES (52, '2021-04-17 15:16:05', '订单编号2', '菜品名称2', '菜品类型2', 2, 2, 2, '2021-04-17 15:16:05', '备注2', '账号2', '姓名2', '是', '', '未支付');
INSERT INTO `caipindingdan` VALUES (53, '2021-04-17 15:16:05', '订单编号3', '菜品名称3', '菜品类型3', 3, 3, 3, '2021-04-17 15:16:05', '备注3', '账号3', '姓名3', '是', '', '未支付');
INSERT INTO `caipindingdan` VALUES (54, '2021-04-17 15:16:05', '订单编号4', '菜品名称4', '菜品类型4', 4, 4, 4, '2021-04-17 15:16:05', '备注4', '账号4', '姓名4', '是', '', '未支付');
INSERT INTO `caipindingdan` VALUES (55, '2021-04-17 15:16:05', '订单编号5', '菜品名称5', '菜品类型5', 5, 5, 5, '2021-04-17 15:16:05', '备注5', '账号5', '姓名5', '是', '', '未支付');
INSERT INTO `caipindingdan` VALUES (56, '2021-04-17 15:16:05', '订单编号6', '菜品名称6', '菜品类型6', 6, 6, 6, '2021-04-17 15:16:05', '备注6', '账号6', '姓名6', '是', '', '未支付');
INSERT INTO `caipindingdan` VALUES (1618644707596, '2021-04-17 15:31:46', '202141715313651160229', '猫屎咖啡', '咖啡', 50, 1, 50, '2021-03-31 00:00:00', '点单', '001', '梨儿', '是', '同意，审核用户购买', '已支付');

-- ----------------------------
-- Table structure for caipinleixing
-- ----------------------------
DROP TABLE IF EXISTS `caipinleixing`;
CREATE TABLE `caipinleixing`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `fenlei` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '分类',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1618644142554 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '菜品类型' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of caipinleixing
-- ----------------------------
INSERT INTO `caipinleixing` VALUES (41, '2021-04-17 15:16:05', '分类1');
INSERT INTO `caipinleixing` VALUES (42, '2021-04-17 15:16:05', '分类2');
INSERT INTO `caipinleixing` VALUES (43, '2021-04-17 15:16:05', '分类3');
INSERT INTO `caipinleixing` VALUES (44, '2021-04-17 15:16:05', '分类4');
INSERT INTO `caipinleixing` VALUES (45, '2021-04-17 15:16:05', '分类5');
INSERT INTO `caipinleixing` VALUES (46, '2021-04-17 15:16:05', '分类6');
INSERT INTO `caipinleixing` VALUES (1618644142553, '2021-04-17 15:22:22', '咖啡');

-- ----------------------------
-- Table structure for chongwudingdan
-- ----------------------------
DROP TABLE IF EXISTS `chongwudingdan`;
CREATE TABLE `chongwudingdan`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `chongwumingcheng` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '宠物名称',
  `chongwuleixing` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '宠物类型',
  `pinzhong` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '品种',
  `zhanghao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `goumairiqi` date NULL DEFAULT NULL COMMENT '购买日期',
  `sfsh` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '否' COMMENT '是否审核',
  `shhf` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '审核回复',
  `ispay` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '未支付' COMMENT '是否支付',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1618645045778 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '宠物订单' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of chongwudingdan
-- ----------------------------
INSERT INTO `chongwudingdan` VALUES (81, '2021-04-17 15:16:06', '宠物名称1', '宠物类型1', '品种1', '账号1', '姓名1', '2021-04-17', '是', '', '未支付');
INSERT INTO `chongwudingdan` VALUES (82, '2021-04-17 15:16:06', '宠物名称2', '宠物类型2', '品种2', '账号2', '姓名2', '2021-04-17', '是', '', '未支付');
INSERT INTO `chongwudingdan` VALUES (83, '2021-04-17 15:16:06', '宠物名称3', '宠物类型3', '品种3', '账号3', '姓名3', '2021-04-17', '是', '', '未支付');
INSERT INTO `chongwudingdan` VALUES (84, '2021-04-17 15:16:06', '宠物名称4', '宠物类型4', '品种4', '账号4', '姓名4', '2021-04-17', '是', '', '未支付');
INSERT INTO `chongwudingdan` VALUES (85, '2021-04-17 15:16:06', '宠物名称5', '宠物类型5', '品种5', '账号5', '姓名5', '2021-04-17', '是', '', '未支付');
INSERT INTO `chongwudingdan` VALUES (86, '2021-04-17 15:16:06', '宠物名称6', '宠物类型6', '品种6', '账号6', '姓名6', '2021-04-17', '是', '', '未支付');
INSERT INTO `chongwudingdan` VALUES (1618645045777, '2021-04-17 15:37:25', '白色小马', '狗', '狗狗', '001', '梨儿', '2021-04-01', '是', '用户喜欢并购买宠物订单管理', '已支付');

-- ----------------------------
-- Table structure for chongwujiyang
-- ----------------------------
DROP TABLE IF EXISTS `chongwujiyang`;
CREATE TABLE `chongwujiyang`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `chongwumingcheng` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '宠物名称',
  `chongwuleixing` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '宠物类型',
  `pinzhong` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '品种',
  `tupian` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '图片',
  `jiyangshijian` date NULL DEFAULT NULL COMMENT '寄养时间',
  `linghuishijian` date NULL DEFAULT NULL COMMENT '领回时间',
  `zhanghao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `sfsh` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '否' COMMENT '是否审核',
  `shhf` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '审核回复',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1618645163009 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '宠物寄养' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of chongwujiyang
-- ----------------------------
INSERT INTO `chongwujiyang` VALUES (91, '2021-04-17 15:16:06', '宠物名称1', '宠物类型1', '品种1', 'http://localhost:8080/springbootx9rzc/upload/chongwujiyang_tupian1.jpg', '2021-04-17', '2021-04-17', '账号1', '姓名1', '是', '');
INSERT INTO `chongwujiyang` VALUES (92, '2021-04-17 15:16:06', '宠物名称2', '宠物类型2', '品种2', 'http://localhost:8080/springbootx9rzc/upload/chongwujiyang_tupian2.jpg', '2021-04-17', '2021-04-17', '账号2', '姓名2', '是', '');
INSERT INTO `chongwujiyang` VALUES (93, '2021-04-17 15:16:06', '宠物名称3', '宠物类型3', '品种3', 'http://localhost:8080/springbootx9rzc/upload/chongwujiyang_tupian3.jpg', '2021-04-17', '2021-04-17', '账号3', '姓名3', '是', '');
INSERT INTO `chongwujiyang` VALUES (94, '2021-04-17 15:16:06', '宠物名称4', '宠物类型4', '品种4', 'http://localhost:8080/springbootx9rzc/upload/chongwujiyang_tupian4.jpg', '2021-04-17', '2021-04-17', '账号4', '姓名4', '是', '');
INSERT INTO `chongwujiyang` VALUES (95, '2021-04-17 15:16:06', '宠物名称5', '宠物类型5', '品种5', 'http://localhost:8080/springbootx9rzc/upload/chongwujiyang_tupian5.jpg', '2021-04-17', '2021-04-17', '账号5', '姓名5', '是', '');
INSERT INTO `chongwujiyang` VALUES (96, '2021-04-17 15:16:06', '宠物名称6', '宠物类型6', '品种6', 'http://localhost:8080/springbootx9rzc/upload/chongwujiyang_tupian6.jpg', '2021-04-17', '2021-04-17', '账号6', '姓名6', '是', '');
INSERT INTO `chongwujiyang` VALUES (1618645163008, '2021-04-17 15:39:22', '白色小马', '狗', '狗狗', 'http://localhost:8080/springbootx9rzc/upload/1618645139118.jpg', '2021-04-03', '2021-04-10', '001', '梨儿', '是', '宠物的寄养');

-- ----------------------------
-- Table structure for chongwutiyan
-- ----------------------------
DROP TABLE IF EXISTS `chongwutiyan`;
CREATE TABLE `chongwutiyan`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `chongwumingcheng` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '宠物名称',
  `chongwuleixing` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '宠物类型',
  `pinzhong` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '品种',
  `tupian` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '图片',
  `hudongxiangmu` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '互动项目',
  `tiyanshijian` datetime(0) NULL DEFAULT NULL COMMENT '体验时间',
  `beizhu` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  `zhanghao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '姓名',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1618644756145 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '宠物体验' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of chongwutiyan
-- ----------------------------
INSERT INTO `chongwutiyan` VALUES (71, '2021-04-17 15:16:06', '宠物名称1', '宠物类型1', '品种1', 'http://localhost:8080/springbootx9rzc/upload/chongwutiyan_tupian1.jpg', '互动项目1', '2021-04-17 15:16:06', '备注1', '账号1', '姓名1');
INSERT INTO `chongwutiyan` VALUES (72, '2021-04-17 15:16:06', '宠物名称2', '宠物类型2', '品种2', 'http://localhost:8080/springbootx9rzc/upload/chongwutiyan_tupian2.jpg', '互动项目2', '2021-04-17 15:16:06', '备注2', '账号2', '姓名2');
INSERT INTO `chongwutiyan` VALUES (73, '2021-04-17 15:16:06', '宠物名称3', '宠物类型3', '品种3', 'http://localhost:8080/springbootx9rzc/upload/chongwutiyan_tupian3.jpg', '互动项目3', '2021-04-17 15:16:06', '备注3', '账号3', '姓名3');
INSERT INTO `chongwutiyan` VALUES (74, '2021-04-17 15:16:06', '宠物名称4', '宠物类型4', '品种4', 'http://localhost:8080/springbootx9rzc/upload/chongwutiyan_tupian4.jpg', '互动项目4', '2021-04-17 15:16:06', '备注4', '账号4', '姓名4');
INSERT INTO `chongwutiyan` VALUES (75, '2021-04-17 15:16:06', '宠物名称5', '宠物类型5', '品种5', 'http://localhost:8080/springbootx9rzc/upload/chongwutiyan_tupian5.jpg', '互动项目5', '2021-04-17 15:16:06', '备注5', '账号5', '姓名5');
INSERT INTO `chongwutiyan` VALUES (76, '2021-04-17 15:16:06', '宠物名称6', '宠物类型6', '品种6', 'http://localhost:8080/springbootx9rzc/upload/chongwutiyan_tupian6.jpg', '互动项目6', '2021-04-17 15:16:06', '备注6', '账号6', '姓名6');
INSERT INTO `chongwutiyan` VALUES (1618644756144, '2021-04-17 15:32:35', '白色小马', '狗', '狗狗', 'http://localhost:8080/springbootx9rzc/upload/1618644284846.jpg', '项目1', '2021-03-31 00:00:00', '选择互动项目', '001', '梨儿');

-- ----------------------------
-- Table structure for chongwuxinxi
-- ----------------------------
DROP TABLE IF EXISTS `chongwuxinxi`;
CREATE TABLE `chongwuxinxi`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `chongwumingcheng` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '宠物名称',
  `chongwuleixing` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '宠物类型',
  `pinzhong` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '品种',
  `tupian` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '图片',
  `nianling` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '年龄',
  `xingbie` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '性别',
  `xingqing` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '性情',
  `chongwuxiangqing` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '宠物详情',
  `thumbsupnum` int NULL DEFAULT 0 COMMENT '赞',
  `crazilynum` int NULL DEFAULT 0 COMMENT '踩',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1618644322599 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '宠物信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of chongwuxinxi
-- ----------------------------
INSERT INTO `chongwuxinxi` VALUES (61, '2021-04-17 15:16:05', '宠物名称1', '宠物类型1', '品种1', 'http://localhost:8080/springbootx9rzc/upload/chongwuxinxi_tupian1.jpg', '年龄1', '公', '性情1', '宠物详情1', 1, 1);
INSERT INTO `chongwuxinxi` VALUES (62, '2021-04-17 15:16:05', '宠物名称2', '宠物类型2', '品种2', 'http://localhost:8080/springbootx9rzc/upload/chongwuxinxi_tupian2.jpg', '年龄2', '公', '性情2', '宠物详情2', 2, 2);
INSERT INTO `chongwuxinxi` VALUES (63, '2021-04-17 15:16:05', '宠物名称3', '宠物类型3', '品种3', 'http://localhost:8080/springbootx9rzc/upload/chongwuxinxi_tupian3.jpg', '年龄3', '公', '性情3', '宠物详情3', 3, 3);
INSERT INTO `chongwuxinxi` VALUES (64, '2021-04-17 15:16:05', '宠物名称4', '宠物类型4', '品种4', 'http://localhost:8080/springbootx9rzc/upload/chongwuxinxi_tupian4.jpg', '年龄4', '公', '性情4', '宠物详情4', 4, 4);
INSERT INTO `chongwuxinxi` VALUES (65, '2021-04-17 15:16:05', '宠物名称5', '宠物类型5', '品种5', 'http://localhost:8080/springbootx9rzc/upload/chongwuxinxi_tupian5.jpg', '年龄5', '公', '性情5', '宠物详情5', 5, 5);
INSERT INTO `chongwuxinxi` VALUES (66, '2021-04-17 15:16:05', '宠物名称6', '宠物类型6', '品种6', 'http://localhost:8080/springbootx9rzc/upload/chongwuxinxi_tupian6.jpg', '年龄6', '公', '性情6', '宠物详情6', 6, 6);
INSERT INTO `chongwuxinxi` VALUES (1618644322598, '2021-04-17 15:25:21', '白色小马', '狗', '狗狗', 'http://localhost:8080/springbootx9rzc/upload/1618644284846.jpg', '2', '公', '温和', '<p>白色小马</p><p>这里写宠物简介，可以文字和图片</p><p><img src=\"http://localhost:8080/springbootx9rzc/upload/1618644320132.jpg\"></p>', 0, 0);

-- ----------------------------
-- Table structure for config
-- ----------------------------
DROP TABLE IF EXISTS `config`;
CREATE TABLE `config`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '配置参数名称',
  `value` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '配置参数值',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '配置文件' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of config
-- ----------------------------
INSERT INTO `config` VALUES (1, 'picture1', 'http://localhost:8080/springbootx9rzc/upload/picture1.jpg');
INSERT INTO `config` VALUES (2, 'picture2', 'http://localhost:8080/springbootx9rzc/upload/picture2.jpg');
INSERT INTO `config` VALUES (3, 'picture3', 'http://localhost:8080/springbootx9rzc/upload/picture3.jpg');
INSERT INTO `config` VALUES (6, 'homepage', 'http://localhost:8080/springbootx9rzc/upload/1618644635366.jpg');

-- ----------------------------
-- Table structure for discusschongwuxinxi
-- ----------------------------
DROP TABLE IF EXISTS `discusschongwuxinxi`;
CREATE TABLE `discusschongwuxinxi`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `refid` bigint NOT NULL COMMENT '关联表id',
  `userid` bigint NOT NULL COMMENT '用户id',
  `nickname` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户名',
  `content` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '评论内容',
  `reply` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '回复内容',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 197 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '宠物信息评论表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of discusschongwuxinxi
-- ----------------------------
INSERT INTO `discusschongwuxinxi` VALUES (191, '2021-04-17 15:16:06', 1, 1, '用户名1', '评论内容1', '回复内容1');
INSERT INTO `discusschongwuxinxi` VALUES (192, '2021-04-17 15:16:06', 2, 2, '用户名2', '评论内容2', '回复内容2');
INSERT INTO `discusschongwuxinxi` VALUES (193, '2021-04-17 15:16:06', 3, 3, '用户名3', '评论内容3', '回复内容3');
INSERT INTO `discusschongwuxinxi` VALUES (194, '2021-04-17 15:16:06', 4, 4, '用户名4', '评论内容4', '回复内容4');
INSERT INTO `discusschongwuxinxi` VALUES (195, '2021-04-17 15:16:06', 5, 5, '用户名5', '评论内容5', '回复内容5');
INSERT INTO `discusschongwuxinxi` VALUES (196, '2021-04-17 15:16:06', 6, 6, '用户名6', '评论内容6', '回复内容6');

-- ----------------------------
-- Table structure for discusskafeicaipin
-- ----------------------------
DROP TABLE IF EXISTS `discusskafeicaipin`;
CREATE TABLE `discusskafeicaipin`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `refid` bigint NOT NULL COMMENT '关联表id',
  `userid` bigint NOT NULL COMMENT '用户id',
  `nickname` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户名',
  `content` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '评论内容',
  `reply` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '回复内容',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1618644688814 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '咖啡菜品评论表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of discusskafeicaipin
-- ----------------------------
INSERT INTO `discusskafeicaipin` VALUES (181, '2021-04-17 15:16:06', 1, 1, '用户名1', '评论内容1', '回复内容1');
INSERT INTO `discusskafeicaipin` VALUES (182, '2021-04-17 15:16:06', 2, 2, '用户名2', '评论内容2', '回复内容2');
INSERT INTO `discusskafeicaipin` VALUES (183, '2021-04-17 15:16:06', 3, 3, '用户名3', '评论内容3', '回复内容3');
INSERT INTO `discusskafeicaipin` VALUES (184, '2021-04-17 15:16:06', 4, 4, '用户名4', '评论内容4', '回复内容4');
INSERT INTO `discusskafeicaipin` VALUES (185, '2021-04-17 15:16:06', 5, 5, '用户名5', '评论内容5', '回复内容5');
INSERT INTO `discusskafeicaipin` VALUES (186, '2021-04-17 15:16:06', 6, 6, '用户名6', '评论内容6', '回复内容6');
INSERT INTO `discusskafeicaipin` VALUES (1618644688813, '2021-04-17 15:31:28', 1618644207069, 1618643953483, '001', '这里可以评论', NULL);

-- ----------------------------
-- Table structure for discusszhoubianshangpin
-- ----------------------------
DROP TABLE IF EXISTS `discusszhoubianshangpin`;
CREATE TABLE `discusszhoubianshangpin`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `refid` bigint NOT NULL COMMENT '关联表id',
  `userid` bigint NOT NULL COMMENT '用户id',
  `nickname` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户名',
  `content` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '评论内容',
  `reply` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '回复内容',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 207 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '周边商品评论表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of discusszhoubianshangpin
-- ----------------------------
INSERT INTO `discusszhoubianshangpin` VALUES (201, '2021-04-17 15:16:06', 1, 1, '用户名1', '评论内容1', '回复内容1');
INSERT INTO `discusszhoubianshangpin` VALUES (202, '2021-04-17 15:16:06', 2, 2, '用户名2', '评论内容2', '回复内容2');
INSERT INTO `discusszhoubianshangpin` VALUES (203, '2021-04-17 15:16:06', 3, 3, '用户名3', '评论内容3', '回复内容3');
INSERT INTO `discusszhoubianshangpin` VALUES (204, '2021-04-17 15:16:06', 4, 4, '用户名4', '评论内容4', '回复内容4');
INSERT INTO `discusszhoubianshangpin` VALUES (205, '2021-04-17 15:16:06', 5, 5, '用户名5', '评论内容5', '回复内容5');
INSERT INTO `discusszhoubianshangpin` VALUES (206, '2021-04-17 15:16:06', 6, 6, '用户名6', '评论内容6', '回复内容6');

-- ----------------------------
-- Table structure for hudongxiangmu
-- ----------------------------
DROP TABLE IF EXISTS `hudongxiangmu`;
CREATE TABLE `hudongxiangmu`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `xiangmu` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '项目',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1618644930819 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '互动项目' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of hudongxiangmu
-- ----------------------------
INSERT INTO `hudongxiangmu` VALUES (111, '2021-04-17 15:16:06', '项目1');
INSERT INTO `hudongxiangmu` VALUES (112, '2021-04-17 15:16:06', '项目2');
INSERT INTO `hudongxiangmu` VALUES (113, '2021-04-17 15:16:06', '项目3');
INSERT INTO `hudongxiangmu` VALUES (114, '2021-04-17 15:16:06', '项目4');
INSERT INTO `hudongxiangmu` VALUES (115, '2021-04-17 15:16:06', '项目5');
INSERT INTO `hudongxiangmu` VALUES (116, '2021-04-17 15:16:06', '项目6');
INSERT INTO `hudongxiangmu` VALUES (1618644930818, '2021-04-17 15:35:30', '剃毛项目');

-- ----------------------------
-- Table structure for jiankangzhuangkuang
-- ----------------------------
DROP TABLE IF EXISTS `jiankangzhuangkuang`;
CREATE TABLE `jiankangzhuangkuang`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `chongwumingcheng` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '宠物名称',
  `chongwuleixing` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '宠物类型',
  `pinzhong` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '品种',
  `tupian` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '图片',
  `zhusheyimiaocishu` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '注射疫苗次数',
  `zhusheshijian` date NULL DEFAULT NULL COMMENT '注射时间',
  `maofaxiujian` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '毛发修剪',
  `xihushijian` date NULL DEFAULT NULL COMMENT '洗护时间',
  `xiangqing` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '详情',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1618645268015 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '健康状况' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiankangzhuangkuang
-- ----------------------------
INSERT INTO `jiankangzhuangkuang` VALUES (101, '2021-04-17 15:16:06', '宠物名称1', '宠物类型1', '品种1', 'http://localhost:8080/springbootx9rzc/upload/jiankangzhuangkuang_tupian1.jpg', '注射疫苗次数1', '2021-04-17', '毛发修剪1', '2021-04-17', '详情1');
INSERT INTO `jiankangzhuangkuang` VALUES (102, '2021-04-17 15:16:06', '宠物名称2', '宠物类型2', '品种2', 'http://localhost:8080/springbootx9rzc/upload/jiankangzhuangkuang_tupian2.jpg', '注射疫苗次数2', '2021-04-17', '毛发修剪2', '2021-04-17', '详情2');
INSERT INTO `jiankangzhuangkuang` VALUES (103, '2021-04-17 15:16:06', '宠物名称3', '宠物类型3', '品种3', 'http://localhost:8080/springbootx9rzc/upload/jiankangzhuangkuang_tupian3.jpg', '注射疫苗次数3', '2021-04-17', '毛发修剪3', '2021-04-17', '详情3');
INSERT INTO `jiankangzhuangkuang` VALUES (104, '2021-04-17 15:16:06', '宠物名称4', '宠物类型4', '品种4', 'http://localhost:8080/springbootx9rzc/upload/jiankangzhuangkuang_tupian4.jpg', '注射疫苗次数4', '2021-04-17', '毛发修剪4', '2021-04-17', '详情4');
INSERT INTO `jiankangzhuangkuang` VALUES (105, '2021-04-17 15:16:06', '宠物名称5', '宠物类型5', '品种5', 'http://localhost:8080/springbootx9rzc/upload/jiankangzhuangkuang_tupian5.jpg', '注射疫苗次数5', '2021-04-17', '毛发修剪5', '2021-04-17', '详情5');
INSERT INTO `jiankangzhuangkuang` VALUES (106, '2021-04-17 15:16:06', '宠物名称6', '宠物类型6', '品种6', 'http://localhost:8080/springbootx9rzc/upload/jiankangzhuangkuang_tupian6.jpg', '注射疫苗次数6', '2021-04-17', '毛发修剪6', '2021-04-17', '详情6');
INSERT INTO `jiankangzhuangkuang` VALUES (1618645268014, '2021-04-17 15:41:07', '白色小马', '狗', '狗狗', 'http://localhost:8080/springbootx9rzc/upload/1618645139118.jpg', '2', '2021-04-05', '1', '2021-04-08', '<p>这里是健康状况管理</p>');

-- ----------------------------
-- Table structure for kafeicaipin
-- ----------------------------
DROP TABLE IF EXISTS `kafeicaipin`;
CREATE TABLE `kafeicaipin`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `caipinbianhao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '菜品编号',
  `caipinmingcheng` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '菜品名称',
  `caipinleixing` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '菜品类型',
  `jiage` int NULL DEFAULT NULL COMMENT '价格',
  `shuliang` int NULL DEFAULT NULL COMMENT '数量',
  `tupian` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '图片',
  `jieshao` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '介绍',
  `thumbsupnum` int NULL DEFAULT 0 COMMENT '赞',
  `crazilynum` int NULL DEFAULT 0 COMMENT '踩',
  `clicktime` datetime(0) NULL DEFAULT NULL COMMENT '最近点击时间',
  `clicknum` int NULL DEFAULT 0 COMMENT '点击次数',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `caipinbianhao`(`caipinbianhao`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1618644207070 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '咖啡菜品' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of kafeicaipin
-- ----------------------------
INSERT INTO `kafeicaipin` VALUES (31, '2021-04-17 15:16:05', '菜品编号1', '菜品名称1', '菜品类型1', 1, 1, 'http://localhost:8080/springbootx9rzc/upload/kafeicaipin_tupian1.jpg', '介绍1', 1, 1, '2021-04-17 15:44:16', 2);
INSERT INTO `kafeicaipin` VALUES (32, '2021-04-17 15:16:05', '菜品编号2', '菜品名称2', '菜品类型2', 2, 2, 'http://localhost:8080/springbootx9rzc/upload/kafeicaipin_tupian2.jpg', '介绍2', 2, 2, '2021-04-17 15:16:05', 2);
INSERT INTO `kafeicaipin` VALUES (33, '2021-04-17 15:16:05', '菜品编号3', '菜品名称3', '菜品类型3', 3, 3, 'http://localhost:8080/springbootx9rzc/upload/kafeicaipin_tupian3.jpg', '介绍3', 3, 3, '2021-04-17 15:16:05', 3);
INSERT INTO `kafeicaipin` VALUES (34, '2021-04-17 15:16:05', '菜品编号4', '菜品名称4', '菜品类型4', 4, 4, 'http://localhost:8080/springbootx9rzc/upload/kafeicaipin_tupian4.jpg', '介绍4', 4, 4, '2021-04-17 15:16:05', 4);
INSERT INTO `kafeicaipin` VALUES (35, '2021-04-17 15:16:05', '菜品编号5', '菜品名称5', '菜品类型5', 5, 5, 'http://localhost:8080/springbootx9rzc/upload/kafeicaipin_tupian5.jpg', '介绍5', 5, 5, '2021-04-17 15:16:05', 5);
INSERT INTO `kafeicaipin` VALUES (1618644207069, '2021-04-17 15:23:26', '1618644160731', '猫屎咖啡', '咖啡', 50, 1, 'http://localhost:8080/springbootx9rzc/upload/1618644178653.jpg', '<p>猫屎咖啡</p><p>这里可以文字、图片</p><p><img src=\"http://localhost:8080/springbootx9rzc/upload/1618644204718.jpg\"></p>', 47, 0, '2021-04-17 15:44:20', 5);

-- ----------------------------
-- Table structure for kanhufuwu
-- ----------------------------
DROP TABLE IF EXISTS `kanhufuwu`;
CREATE TABLE `kanhufuwu`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `chongwumingcheng` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '宠物名称',
  `chongwuleixing` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '宠物类型',
  `pinzhong` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '品种',
  `tupian` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '图片',
  `nianling` int NULL DEFAULT NULL COMMENT '年龄',
  `xingbie` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '性别',
  `xingqing` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '性情',
  `jiyangshijian` date NULL DEFAULT NULL COMMENT '寄养时间',
  `weishi` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '喂食',
  `jianmao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '剪毛',
  `shipin` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '视频',
  `linghuishijian` date NULL DEFAULT NULL COMMENT '领回时间',
  `gonghao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '工号',
  `kanhuxingming` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '看护姓名',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1618645341908 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '看护服务' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of kanhufuwu
-- ----------------------------
INSERT INTO `kanhufuwu` VALUES (121, '2021-04-17 15:16:06', '宠物名称1', '宠物类型1', '品种1', 'http://localhost:8080/springbootx9rzc/upload/kanhufuwu_tupian1.jpg', 1, '公', '性情1', '2021-04-17', '喂食1', '剪毛1', '', '2021-04-17', '工号1', '看护姓名1');
INSERT INTO `kanhufuwu` VALUES (122, '2021-04-17 15:16:06', '宠物名称2', '宠物类型2', '品种2', 'http://localhost:8080/springbootx9rzc/upload/kanhufuwu_tupian2.jpg', 2, '公', '性情2', '2021-04-17', '喂食2', '剪毛2', '', '2021-04-17', '工号2', '看护姓名2');
INSERT INTO `kanhufuwu` VALUES (123, '2021-04-17 15:16:06', '宠物名称3', '宠物类型3', '品种3', 'http://localhost:8080/springbootx9rzc/upload/kanhufuwu_tupian3.jpg', 3, '公', '性情3', '2021-04-17', '喂食3', '剪毛3', '', '2021-04-17', '工号3', '看护姓名3');
INSERT INTO `kanhufuwu` VALUES (124, '2021-04-17 15:16:06', '宠物名称4', '宠物类型4', '品种4', 'http://localhost:8080/springbootx9rzc/upload/kanhufuwu_tupian4.jpg', 4, '公', '性情4', '2021-04-17', '喂食4', '剪毛4', '', '2021-04-17', '工号4', '看护姓名4');
INSERT INTO `kanhufuwu` VALUES (125, '2021-04-17 15:16:06', '宠物名称5', '宠物类型5', '品种5', 'http://localhost:8080/springbootx9rzc/upload/kanhufuwu_tupian5.jpg', 5, '公', '性情5', '2021-04-17', '喂食5', '剪毛5', '', '2021-04-17', '工号5', '看护姓名5');
INSERT INTO `kanhufuwu` VALUES (126, '2021-04-17 15:16:06', '宠物名称6', '宠物类型6', '品种6', 'http://localhost:8080/springbootx9rzc/upload/kanhufuwu_tupian6.jpg', 6, '公', '性情6', '2021-04-17', '喂食6', '剪毛6', '', '2021-04-17', '工号6', '看护姓名6');
INSERT INTO `kanhufuwu` VALUES (1618645341907, '2021-04-17 15:42:21', '白色小马', '狗', '狗狗', 'http://localhost:8080/springbootx9rzc/upload/1618645139118.jpg', 2, '公', '温和', '2021-04-03', '2', '1', 'http://localhost:8080/springbootx9rzc/upload/1618645325888.jpg', '2021-04-10', '900', '李尔');

-- ----------------------------
-- Table structure for kanhushi
-- ----------------------------
DROP TABLE IF EXISTS `kanhushi`;
CREATE TABLE `kanhushi`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `gonghao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工号',
  `mima` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '密码',
  `kanhuxingming` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '看护姓名',
  `xingbie` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '性别',
  `shouji` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '手机',
  `youxiang` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `zhaopian` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '照片',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `gonghao`(`gonghao`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1618643994960 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '看护师' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of kanhushi
-- ----------------------------
INSERT INTO `kanhushi` VALUES (21, '2021-04-17 15:16:05', '看护师1', '123456', '看护姓名1', '男', '13823888881', '773890001@qq.com', 'http://localhost:8080/springbootx9rzc/upload/kanhushi_zhaopian1.jpg');
INSERT INTO `kanhushi` VALUES (22, '2021-04-17 15:16:05', '看护师2', '123456', '看护姓名2', '男', '13823888882', '773890002@qq.com', 'http://localhost:8080/springbootx9rzc/upload/kanhushi_zhaopian2.jpg');
INSERT INTO `kanhushi` VALUES (23, '2021-04-17 15:16:05', '看护师3', '123456', '看护姓名3', '男', '13823888883', '773890003@qq.com', 'http://localhost:8080/springbootx9rzc/upload/kanhushi_zhaopian3.jpg');
INSERT INTO `kanhushi` VALUES (24, '2021-04-17 15:16:05', '看护师4', '123456', '看护姓名4', '男', '13823888884', '773890004@qq.com', 'http://localhost:8080/springbootx9rzc/upload/kanhushi_zhaopian4.jpg');
INSERT INTO `kanhushi` VALUES (25, '2021-04-17 15:16:05', '看护师5', '123456', '看护姓名5', '男', '13823888885', '773890005@qq.com', 'http://localhost:8080/springbootx9rzc/upload/kanhushi_zhaopian5.jpg');
INSERT INTO `kanhushi` VALUES (26, '2021-04-17 15:16:05', '看护师6', '123456', '看护姓名6', '男', '13823888886', '773890006@qq.com', 'http://localhost:8080/springbootx9rzc/upload/kanhushi_zhaopian6.jpg');
INSERT INTO `kanhushi` VALUES (1618643994959, '2021-04-17 15:19:54', '900', '900', '李尔', '男', '15232585212', '900@qq.com', 'http://localhost:8080/springbootx9rzc/upload/1618644095853.jpg');

-- ----------------------------
-- Table structure for shangpingoumai
-- ----------------------------
DROP TABLE IF EXISTS `shangpingoumai`;
CREATE TABLE `shangpingoumai`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `dingdanbianhao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '订单编号',
  `mingcheng` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '名称',
  `leixing` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '类型',
  `shuliang` int NULL DEFAULT NULL COMMENT '数量',
  `jiage` int NULL DEFAULT NULL COMMENT '价格',
  `zongjia` int NULL DEFAULT NULL COMMENT '总价',
  `tupian` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '图片',
  `riqi` date NULL DEFAULT NULL COMMENT '日期',
  `beizhu` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  `zhanghao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `sfsh` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '否' COMMENT '是否审核',
  `shhf` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '审核回复',
  `ispay` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '未支付' COMMENT '是否支付',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `dingdanbianhao`(`dingdanbianhao`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1618644795183 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '商品购买' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of shangpingoumai
-- ----------------------------
INSERT INTO `shangpingoumai` VALUES (151, '2021-04-17 15:16:06', '订单编号1', '名称1', '类型1', 1, 1, 1, 'http://localhost:8080/springbootx9rzc/upload/shangpingoumai_tupian1.jpg', '2021-04-17', '备注1', '账号1', '姓名1', '是', '', '未支付');
INSERT INTO `shangpingoumai` VALUES (152, '2021-04-17 15:16:06', '订单编号2', '名称2', '类型2', 2, 2, 2, 'http://localhost:8080/springbootx9rzc/upload/shangpingoumai_tupian2.jpg', '2021-04-17', '备注2', '账号2', '姓名2', '是', '', '未支付');
INSERT INTO `shangpingoumai` VALUES (153, '2021-04-17 15:16:06', '订单编号3', '名称3', '类型3', 3, 3, 3, 'http://localhost:8080/springbootx9rzc/upload/shangpingoumai_tupian3.jpg', '2021-04-17', '备注3', '账号3', '姓名3', '是', '', '未支付');
INSERT INTO `shangpingoumai` VALUES (154, '2021-04-17 15:16:06', '订单编号4', '名称4', '类型4', 4, 4, 4, 'http://localhost:8080/springbootx9rzc/upload/shangpingoumai_tupian4.jpg', '2021-04-17', '备注4', '账号4', '姓名4', '是', '', '未支付');
INSERT INTO `shangpingoumai` VALUES (155, '2021-04-17 15:16:06', '订单编号5', '名称5', '类型5', 5, 5, 5, 'http://localhost:8080/springbootx9rzc/upload/shangpingoumai_tupian5.jpg', '2021-04-17', '备注5', '账号5', '姓名5', '是', '', '未支付');
INSERT INTO `shangpingoumai` VALUES (156, '2021-04-17 15:16:06', '订单编号6', '名称6', '类型6', 6, 6, 6, 'http://localhost:8080/springbootx9rzc/upload/shangpingoumai_tupian6.jpg', '2021-04-17', '备注6', '账号6', '姓名6', '是', '', '未支付');
INSERT INTO `shangpingoumai` VALUES (1618644795182, '2021-04-17 15:33:14', '202141715325066575876', '小零食', '狗粮', 1, 15, 15, 'http://localhost:8080/springbootx9rzc/upload/1618644406075.jpg', '2021-03-31', '购买零食等周边物品', '001', '梨儿', '是', '看用户购买订单', '已支付');

-- ----------------------------
-- Table structure for shangpinleixing
-- ----------------------------
DROP TABLE IF EXISTS `shangpinleixing`;
CREATE TABLE `shangpinleixing`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `leixing` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '类型',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1618644362402 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '商品类型' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of shangpinleixing
-- ----------------------------
INSERT INTO `shangpinleixing` VALUES (141, '2021-04-17 15:16:06', '类型1');
INSERT INTO `shangpinleixing` VALUES (142, '2021-04-17 15:16:06', '类型2');
INSERT INTO `shangpinleixing` VALUES (143, '2021-04-17 15:16:06', '类型3');
INSERT INTO `shangpinleixing` VALUES (144, '2021-04-17 15:16:06', '类型4');
INSERT INTO `shangpinleixing` VALUES (145, '2021-04-17 15:16:06', '类型5');
INSERT INTO `shangpinleixing` VALUES (146, '2021-04-17 15:16:06', '类型6');
INSERT INTO `shangpinleixing` VALUES (1618644362401, '2021-04-17 15:26:01', '狗粮');

-- ----------------------------
-- Table structure for shangpinruku
-- ----------------------------
DROP TABLE IF EXISTS `shangpinruku`;
CREATE TABLE `shangpinruku`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `rukubianhao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '入库编号',
  `mingcheng` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '名称',
  `leixing` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '类型',
  `shuliang` int NULL DEFAULT NULL COMMENT '数量',
  `jiage` int NULL DEFAULT NULL COMMENT '价格',
  `tupian` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '图片',
  `riqi` date NULL DEFAULT NULL COMMENT '日期',
  `xiangqing` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '详情',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `rukubianhao`(`rukubianhao`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1618644452139 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '商品入库' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of shangpinruku
-- ----------------------------
INSERT INTO `shangpinruku` VALUES (161, '2021-04-17 15:16:06', '入库编号1', '名称1', '类型1', 1, 1, 'http://localhost:8080/springbootx9rzc/upload/shangpinruku_tupian1.jpg', '2021-04-17', '详情1');
INSERT INTO `shangpinruku` VALUES (162, '2021-04-17 15:16:06', '入库编号2', '名称2', '类型2', 2, 2, 'http://localhost:8080/springbootx9rzc/upload/shangpinruku_tupian2.jpg', '2021-04-17', '详情2');
INSERT INTO `shangpinruku` VALUES (163, '2021-04-17 15:16:06', '入库编号3', '名称3', '类型3', 3, 3, 'http://localhost:8080/springbootx9rzc/upload/shangpinruku_tupian3.jpg', '2021-04-17', '详情3');
INSERT INTO `shangpinruku` VALUES (164, '2021-04-17 15:16:06', '入库编号4', '名称4', '类型4', 4, 4, 'http://localhost:8080/springbootx9rzc/upload/shangpinruku_tupian4.jpg', '2021-04-17', '详情4');
INSERT INTO `shangpinruku` VALUES (165, '2021-04-17 15:16:06', '入库编号5', '名称5', '类型5', 5, 5, 'http://localhost:8080/springbootx9rzc/upload/shangpinruku_tupian5.jpg', '2021-04-17', '详情5');
INSERT INTO `shangpinruku` VALUES (166, '2021-04-17 15:16:06', '入库编号6', '名称6', '类型6', 6, 6, 'http://localhost:8080/springbootx9rzc/upload/shangpinruku_tupian6.jpg', '2021-04-17', '详情6');
INSERT INTO `shangpinruku` VALUES (1618644452138, '2021-04-17 15:27:31', '1618644442841', '小零食', '狗粮', 3, 15, 'http://localhost:8080/springbootx9rzc/upload/1618644406075.jpg', '2021-03-31', '<p>一包顶一天</p><p>这里可以文字和图片</p><p><img src=\"http://localhost:8080/springbootx9rzc/upload/1618644435054.jpg\"></p>');

-- ----------------------------
-- Table structure for storeup
-- ----------------------------
DROP TABLE IF EXISTS `storeup`;
CREATE TABLE `storeup`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `userid` bigint NOT NULL COMMENT '用户id',
  `refid` bigint NULL DEFAULT NULL COMMENT '收藏id',
  `tablename` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '表名',
  `name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '收藏名称',
  `picture` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '收藏图片',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1618644765900 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '收藏表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of storeup
-- ----------------------------
INSERT INTO `storeup` VALUES (1618644693613, '2021-04-17 15:31:32', 1618643953483, 1618644207069, 'kafeicaipin', '猫屎咖啡', 'http://localhost:8080/springbootx9rzc/upload/1618644178653.jpg');
INSERT INTO `storeup` VALUES (1618644719549, '2021-04-17 15:31:58', 1618643953483, 1618644322598, 'chongwuxinxi', '白色小马', 'http://localhost:8080/springbootx9rzc/upload/1618644284846.jpg');
INSERT INTO `storeup` VALUES (1618644765899, '2021-04-17 15:32:45', 1618643953483, 1618644437528, 'zhoubianshangpin', '小零食', 'http://localhost:8080/springbootx9rzc/upload/1618644406075.jpg');

-- ----------------------------
-- Table structure for token
-- ----------------------------
DROP TABLE IF EXISTS `token`;
CREATE TABLE `token`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `userid` bigint NOT NULL COMMENT '用户id',
  `username` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户名',
  `tablename` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '表名',
  `role` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '角色',
  `token` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '密码',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '新增时间',
  `expiratedtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '过期时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = 'token表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of token
-- ----------------------------
INSERT INTO `token` VALUES (1, 1618643953483, '001', 'yonghu', '用户', '2ttx1lekkozyoctn9qq7yh1pbbpuqgwm', '2021-04-17 15:20:04', '2021-04-17 16:44:07');
INSERT INTO `token` VALUES (2, 1, 'abo', 'users', '管理员', '0n84w2xgucmuv1pedepor7hgwbzryp6w', '2021-04-17 15:20:18', '2021-04-17 16:43:07');
INSERT INTO `token` VALUES (3, 1618643994959, '900', 'kanhushi', '看护师', 'wyyrcxmevr3ui9tyoa8rxfdpgvpiemr5', '2021-04-17 15:39:40', '2021-04-17 16:40:25');

-- ----------------------------
-- Table structure for users
-- ----------------------------
DROP TABLE IF EXISTS `users`;
CREATE TABLE `users`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `username` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户名',
  `password` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '密码',
  `role` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '管理员' COMMENT '角色',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '新增时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of users
-- ----------------------------
INSERT INTO `users` VALUES (1, 'abo', 'abo', '管理员', '2021-04-17 15:16:06');

-- ----------------------------
-- Table structure for yonghu
-- ----------------------------
DROP TABLE IF EXISTS `yonghu`;
CREATE TABLE `yonghu`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `zhanghao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '账号',
  `mima` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '密码',
  `xingming` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `xingbie` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '性别',
  `shouji` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '手机',
  `youxiang` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `zhaopian` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '照片',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `zhanghao`(`zhanghao`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1618643953484 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of yonghu
-- ----------------------------
INSERT INTO `yonghu` VALUES (11, '2021-04-17 15:16:05', '用户1', '123456', '姓名1', '男', '13823888881', '773890001@qq.com', 'http://localhost:8080/springbootx9rzc/upload/yonghu_zhaopian1.jpg');
INSERT INTO `yonghu` VALUES (12, '2021-04-17 15:16:05', '用户2', '123456', '姓名2', '男', '13823888882', '773890002@qq.com', 'http://localhost:8080/springbootx9rzc/upload/yonghu_zhaopian2.jpg');
INSERT INTO `yonghu` VALUES (13, '2021-04-17 15:16:05', '用户3', '123456', '姓名3', '男', '13823888883', '773890003@qq.com', 'http://localhost:8080/springbootx9rzc/upload/yonghu_zhaopian3.jpg');
INSERT INTO `yonghu` VALUES (14, '2021-04-17 15:16:05', '用户4', '123456', '姓名4', '男', '13823888884', '773890004@qq.com', 'http://localhost:8080/springbootx9rzc/upload/yonghu_zhaopian4.jpg');
INSERT INTO `yonghu` VALUES (15, '2021-04-17 15:16:05', '用户5', '123456', '姓名5', '男', '13823888885', '773890005@qq.com', 'http://localhost:8080/springbootx9rzc/upload/yonghu_zhaopian5.jpg');
INSERT INTO `yonghu` VALUES (16, '2021-04-17 15:16:05', '用户6', '123456', '姓名6', '男', '13823888886', '773890006@qq.com', 'http://localhost:8080/springbootx9rzc/upload/yonghu_zhaopian6.jpg');
INSERT INTO `yonghu` VALUES (1618643953483, '2021-04-17 15:19:13', '001', '001', '梨儿', '女', '13852325852', '001@qq.com', 'http://localhost:8080/springbootx9rzc/upload/1618644056331.jpg');

-- ----------------------------
-- Table structure for zhoubianshangpin
-- ----------------------------
DROP TABLE IF EXISTS `zhoubianshangpin`;
CREATE TABLE `zhoubianshangpin`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `shangpinbianhao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '商品编号',
  `mingcheng` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '名称',
  `leixing` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '类型',
  `shuliang` int NULL DEFAULT NULL COMMENT '数量',
  `jiage` int NULL DEFAULT NULL COMMENT '价格',
  `tupian` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '图片',
  `xiangqing` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '详情',
  `thumbsupnum` int NULL DEFAULT 0 COMMENT '赞',
  `crazilynum` int NULL DEFAULT 0 COMMENT '踩',
  `clicknum` int NULL DEFAULT 0 COMMENT '点击次数',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `shangpinbianhao`(`shangpinbianhao`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1618644437529 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '周边商品' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of zhoubianshangpin
-- ----------------------------
INSERT INTO `zhoubianshangpin` VALUES (131, '2021-04-17 15:16:06', '商品编号1', '名称1', '类型1', 1, 1, 'http://localhost:8080/springbootx9rzc/upload/zhoubianshangpin_tupian1.jpg', '详情1', 1, 1, 1);
INSERT INTO `zhoubianshangpin` VALUES (132, '2021-04-17 15:16:06', '商品编号2', '名称2', '类型2', 2, 2, 'http://localhost:8080/springbootx9rzc/upload/zhoubianshangpin_tupian2.jpg', '详情2', 2, 2, 2);
INSERT INTO `zhoubianshangpin` VALUES (133, '2021-04-17 15:16:06', '商品编号3', '名称3', '类型3', 3, 3, 'http://localhost:8080/springbootx9rzc/upload/zhoubianshangpin_tupian3.jpg', '详情3', 3, 3, 3);
INSERT INTO `zhoubianshangpin` VALUES (134, '2021-04-17 15:16:06', '商品编号4', '名称4', '类型4', 4, 4, 'http://localhost:8080/springbootx9rzc/upload/zhoubianshangpin_tupian4.jpg', '详情4', 4, 4, 4);
INSERT INTO `zhoubianshangpin` VALUES (135, '2021-04-17 15:16:06', '商品编号5', '名称5', '类型5', 5, 5, 'http://localhost:8080/springbootx9rzc/upload/zhoubianshangpin_tupian5.jpg', '详情5', 5, 5, 5);
INSERT INTO `zhoubianshangpin` VALUES (136, '2021-04-17 15:16:06', '商品编号6', '名称6', '类型6', 6, 6, 'http://localhost:8080/springbootx9rzc/upload/zhoubianshangpin_tupian6.jpg', '详情6', 6, 6, 6);
INSERT INTO `zhoubianshangpin` VALUES (1618644437528, '2021-04-17 15:27:17', '1618644390124', '小零食', '狗粮', 3, 15, 'http://localhost:8080/springbootx9rzc/upload/1618644406075.jpg', '<p>一包顶一天</p><p>这里可以文字和图片</p><p><img src=\"http://localhost:8080/springbootx9rzc/upload/1618644435054.jpg\"></p>', 0, 0, 3);

SET FOREIGN_KEY_CHECKS = 1;
