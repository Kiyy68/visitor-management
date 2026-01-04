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

 Date: 04/01/2026 22:53:06
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for sys_visit_record
-- ----------------------------
DROP TABLE IF EXISTS `sys_visit_record`;
CREATE TABLE `sys_visit_record`  (
  `record_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '记录ID',
  `visitor_id` bigint(0) NOT NULL COMMENT '访客ID',
  `check_in_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '入场时间',
  `check_out_time` datetime(0) NULL DEFAULT NULL COMMENT '离场时间',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '状态（0在场 1已离开）',
  `host_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '被访人姓名',
  `host_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '被访人电话',
  `host_unit` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '被访单位/部门',
  `reason` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '访问事由（字典）',
  `reason_detail` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '事由详情',
  `qr_code` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '二维码路径',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0正常 2删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '登记人',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`record_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 128 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '访客进出记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_visit_record
-- ----------------------------
INSERT INTO `sys_visit_record` VALUES (123, 123, '2025-12-31 00:00:00', '2025-12-31 09:46:40', '1', '唐嘉富', '', '', '', '', '', '0', '', '2025-12-31 09:10:39', '', NULL);
INSERT INTO `sys_visit_record` VALUES (124, 116, '2025-12-31 00:00:00', '2025-12-31 09:46:52', '1', '戴炳炎', '', '', '', '', '', '0', '', '2025-12-31 09:11:11', '', NULL);
INSERT INTO `sys_visit_record` VALUES (125, 123, '2025-12-31 00:00:00', '2025-12-31 09:46:57', '1', '唐嘉富', '', '', '', '', '', '0', '', '2025-12-31 09:23:13', '', NULL);
INSERT INTO `sys_visit_record` VALUES (127, 123, '2025-12-31 00:00:00', '2025-12-31 10:18:37', '1', '唐嘉富', '', '', '', '', '', '0', '', '2025-12-31 09:49:55', '', NULL);
INSERT INTO `sys_visit_record` VALUES (128, 123, '2025-12-31 00:00:00', NULL, '0', '唐嘉富', '', '', '', '', '', '0', '', '2025-12-31 09:50:10', '', NULL);
INSERT INTO `sys_visit_record` VALUES (129, 123, '2026-01-04 00:00:00', '2026-01-04 22:41:48', '1', '唐嘉富', '', '', '', '', '', '0', '', '2026-01-04 22:41:43', '', NULL);

SET FOREIGN_KEY_CHECKS = 1;
