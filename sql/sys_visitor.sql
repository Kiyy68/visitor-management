/*
 Navicat Premium Data Transfer

 Source Server         : RuoYi
 Source Server Type    : MySQL
 Source Server Version : 80042
 Source Host           : localhost:3306
 Source Schema         : ruoyi_asset

 Target Server Type    : MySQL
 Target Server Version : 80042
 File Encoding         : 65001

 Date: 04/01/2026 22:53:16
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for sys_visitor
-- ----------------------------
DROP TABLE IF EXISTS `sys_visitor`;
CREATE TABLE `sys_visitor`  (
  `visitor_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '访客ID',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '姓名',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '手机号',
  `id_card` varchar(18) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '身份证号',
  `gender` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '性别（0男 1女 2未知）',
  `address` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '住址',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '备注',
  `visit_count` int(0) NULL DEFAULT 0 COMMENT '访问次数',
  `last_visit_time` datetime(0) NULL DEFAULT NULL COMMENT '最近访问时间',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0正常 2删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`visitor_id`) USING BTREE,
  UNIQUE INDEX `uk_phone`(`phone`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 118 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '社区访客表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_visitor
-- ----------------------------
INSERT INTO `sys_visitor` VALUES (116, '唐嘉富', '18573525532', '1919', '男', '', '', 0, '2025-12-30 00:00:00', '0', '', '2025-12-31 09:11:10', '', '2025-12-31 09:53:35');
INSERT INTO `sys_visitor` VALUES (117, '戴炳炎', '15869818284', NULL, '0', '', '', 0, NULL, '0', '', '2025-12-31 09:13:03', '', NULL);

SET FOREIGN_KEY_CHECKS = 1;
