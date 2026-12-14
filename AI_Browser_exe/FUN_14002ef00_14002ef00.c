// FUN_14002ef00 @ 14002ef00

/* WARNING: Removing unreachable block (ram,0x00014002f37f) */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

ulonglong FUN_14002ef00(void)

{
  undefined1 auVar1 [60];
  undefined1 auVar2 [16];
  undefined1 auVar3 [16];
  undefined1 auVar4 [16];
  float fVar5;
  float fVar6;
  uint uVar7;
  float fVar8;
  undefined1 auVar9 [16];
  undefined1 in_ZMM0 [64];
  undefined4 uVar35;
  undefined1 auVar10 [64];
  undefined1 auVar11 [64];
  undefined1 auVar12 [64];
  undefined1 auVar13 [64];
  undefined1 auVar14 [64];
  undefined1 auVar15 [64];
  undefined1 auVar16 [64];
  undefined1 auVar17 [64];
  undefined1 auVar18 [64];
  undefined1 auVar19 [64];
  undefined1 auVar20 [64];
  undefined1 auVar21 [64];
  undefined1 auVar22 [64];
  undefined1 auVar23 [64];
  undefined1 auVar24 [64];
  undefined1 auVar25 [64];
  undefined1 auVar26 [64];
  undefined1 auVar27 [64];
  undefined1 auVar28 [64];
  undefined1 auVar29 [64];
  undefined1 auVar30 [64];
  undefined1 auVar31 [64];
  undefined1 auVar32 [64];
  undefined1 auVar33 [64];
  undefined1 auVar34 [64];
  float fVar36;
  double dVar37;
  undefined1 in_ZMM1 [64];
  double dVar38;
  undefined1 auVar39 [16];
  double dVar42;
  undefined1 auVar40 [16];
  undefined1 auVar41 [16];
  undefined1 auVar43 [16];
  undefined1 auVar44 [16];
  undefined1 in_ZMM3 [64];
  undefined1 auVar45 [64];
  undefined1 auVar46 [16];
  undefined1 auVar47 [16];
  ulonglong uVar48;
  undefined1 auVar49 [16];
  double dVar50;
  undefined1 extraout_var [60];
  undefined1 extraout_var_00 [60];
  undefined1 extraout_var_01 [60];
  undefined1 extraout_var_02 [60];
  undefined1 extraout_var_03 [60];
  undefined1 extraout_var_04 [60];
  undefined1 extraout_var_05 [60];
  undefined1 extraout_var_06 [60];
  undefined1 extraout_var_07 [60];
  undefined1 extraout_var_08 [60];
  undefined1 extraout_var_09 [60];
  undefined1 extraout_var_10 [60];
  undefined1 extraout_var_11 [60];
  undefined1 extraout_var_12 [60];
  undefined1 extraout_var_13 [60];
  undefined1 extraout_var_14 [60];
  undefined1 extraout_var_15 [60];
  undefined1 extraout_var_16 [60];
  undefined1 extraout_var_17 [60];
  undefined1 extraout_var_18 [60];
  undefined1 extraout_var_19 [60];
  undefined1 extraout_var_20 [60];
  
  fVar8 = in_ZMM0._0_4_;
  auVar23._16_48_ = in_ZMM0._16_48_;
  if (DAT_140073fbc != 0) {
    auVar47 = vpunpckldq_avx(in_ZMM1._0_16_,in_ZMM0._0_16_);
    auVar43 = (undefined1  [16])0x0;
    uVar48 = 0;
    fVar36 = auVar47._0_4_;
    fVar5 = ABS(fVar36);
    fVar6 = ABS(fVar8);
    if ((uint)fVar5 < 0x7f800000) {
      if ((uint)fVar5 < 0x3f800001) {
        if (fVar5 == 0.0) {
          if ((uint)fVar6 < 0x7f800001) {
            return 0x3f800000;
          }
          if (0x7fbfffff < (uint)fVar6) {
            return 0x3f800000;
          }
          auVar26._0_4_ = FUN_140040594(fVar8,fVar36,(float)((uint)fVar6 | 0x400000),DAT_14005b9f8);
          auVar26._4_60_ = extraout_var_12;
          return auVar26._0_8_;
        }
        if (fVar36 == 1.0) {
          if ((uint)fVar6 < 0x7f800001) {
            return in_ZMM0._0_8_;
          }
          auVar25._0_4_ = FUN_140040594(fVar8,1.0,(float)((uint)fVar8 | 0x400000),DAT_14005b9f8);
          auVar25._4_60_ = extraout_var_11;
          return auVar25._0_8_;
        }
      }
      if ((uint)fVar6 < 0x7f800000) {
        auVar47 = vcvtps2pd_avx(auVar47);
        auVar23 = ZEXT1664(auVar47);
        if ((int)fVar8 < 0x3f880000) {
          if ((int)fVar8 < 1) {
            if (fVar6 == 0.0) {
              fVar5 = fVar36;
              if ((int)fVar36 < 0) {
                fVar5 = INFINITY;
              }
              fVar6 = 0.0;
              if ((int)fVar36 < 0) {
                fVar6 = INFINITY;
              }
              uVar7 = 0;
              if (0 < (int)fVar36) {
                fVar5 = 0.0;
              }
              if (((uint)fVar36 & 0x7f800000) < 0x4b000001) {
                uVar7 = vstmxcsr_avx();
                vldmxcsr_avx(uVar7 | 0x1f80);
                vldmxcsr_avx(uVar7);
                uVar7 = 0;
                if ((float)(int)ROUND(fVar36) == fVar36) {
                  if (((int)ROUND(fVar36) & 1U) == 0) {
                    uVar7 = 0;
                  }
                  else {
                    uVar7 = (uint)fVar8 & 0x80000000;
                  }
                }
              }
              fVar5 = (float)(uVar7 | (uint)fVar5);
              if (fVar6 == 0.0) {
                return (ulonglong)(uint)fVar5;
              }
              auVar24._0_4_ = FUN_140040594(fVar5,fVar36,fVar5,DAT_14005b9f4);
              auVar24._4_60_ = extraout_var_10;
              return auVar24._0_8_;
            }
            if (((uint)fVar36 & 0x7f800000) < 0x4b000001) {
              uVar7 = vstmxcsr_avx();
              vldmxcsr_avx(uVar7 | 0x1f80);
              vldmxcsr_avx(uVar7);
              if ((float)(int)ROUND(fVar36) != fVar36) {
                auVar34._0_4_ = FUN_140040594(auVar47._0_4_,fVar36,-NAN,DAT_14005ba04);
                auVar34._4_60_ = extraout_var_20;
                return auVar34._0_8_;
              }
              if (((int)ROUND(fVar36) & 1U) != 0) {
                auVar43 = ZEXT416(DAT_14005ba5c);
              }
            }
          }
          uVar48 = auVar43._0_8_;
          auVar40 = vpshufd_avx(auVar47,0xee);
          dVar37 = auVar40._0_8_ - DAT_14005ba4c;
          if ((ulonglong)ABS(dVar37) < (ulonglong)DAT_14005ba44) {
            vpshufd_avx(auVar43,0x44);
            dVar50 = dVar37 / (dVar37 + DAT_14005ba54);
            dVar38 = dVar50 + dVar50;
            dVar42 = dVar38 * dVar38;
            auVar47._8_8_ = 0;
            auVar47._0_8_ = dVar42;
            auVar47 = vpshufd_avx(auVar47,0x44);
            auVar43._8_8_ = 0;
            auVar43._0_8_ = dVar42 * dVar42 * dVar38 * dVar42;
            auVar40._8_8_ = 0;
            auVar40._0_8_ = dVar38 * dVar42;
            auVar43 = vunpcklpd_avx(auVar40,auVar43);
            auVar41._0_8_ = auVar43._0_8_ * (auVar47._0_8_ * _DAT_14005ba70 + _DAT_14005ba80);
            auVar41._8_8_ = auVar43._8_8_ * (auVar47._8_8_ * _UNK_14005ba78 + _UNK_14005ba88);
            auVar47 = vpshufd_avx(auVar41,0xee);
            fVar8 = auVar47._0_4_;
            auVar49._8_8_ = 0;
            auVar49._0_8_ = dVar50 * dVar37;
            auVar43 = vpshufd_avx(auVar49,0xee);
            uVar48 = auVar43._0_8_;
            dVar37 = dVar37 + ((auVar47._0_8_ + auVar41._0_8_) - dVar50 * dVar37);
            goto LAB_14002effe;
          }
        }
        auVar43 = vpshufd_avx(auVar47,0xee);
        auVar43 = vpand_avx(auVar43,_DAT_14005bad0);
        uVar7 = (auVar43._4_4_ >> 0xc) + (uint)((auVar43._0_8_ >> 0x2b & 1) != 0);
        auVar3._8_8_ = _UNK_14005bab8;
        auVar3._0_8_ = DAT_14005bab0;
        auVar40 = vpor_avx(auVar43,auVar3);
        auVar43 = vpshufd_avx(auVar40,0xee);
        auVar43 = vpsrlq_avx(auVar43,0x34);
        auVar4._8_8_ = _UNK_14005bac8;
        auVar4._0_8_ = _DAT_14005bac0;
        auVar43 = vpsubq_avx(auVar43,auVar4);
        auVar43 = vcvtdq2pd_avx(auVar43);
        dVar37 = ((double)((ulonglong)(uVar7 | 0x3fe00) << 0x2c) - auVar40._0_8_) *
                 *(double *)(&DAT_14005fe10 + (ulonglong)uVar7 * 8);
        dVar37 = dVar37 * (dVar37 * (dVar37 * DAT_14005ba14 + DAT_14005bab0) + DAT_14005ba4c);
        dVar38 = auVar47._0_8_ *
                 ((auVar43._0_8_ * DAT_14005ba1c +
                  *(double *)(&DAT_14005bae0 + (ulonglong)uVar7 * 8)) - dVar37);
        fVar8 = SUB84(dVar37,0);
        if (DAT_14005ba24 < dVar38) {
          auVar33._0_4_ =
               FUN_140040594(SUB84(dVar38,0),fVar8,(float)((uint)(float)uVar48 | 0x7f800000),
                             DAT_14005ba10);
          auVar33._4_60_ = extraout_var_19;
          return auVar33._0_8_;
        }
        if (DAT_14005ba2c < dVar38) {
          auVar44._0_8_ = dVar38 * _DAT_14005baa0;
          auVar44._8_8_ = _UNK_14005baa8 * 0.0;
          auVar43 = vcvtpd2dq_avx(auVar44);
          auVar47 = vcvtdq2pd_avx(auVar43);
          dVar38 = -(auVar47._0_8_ * DAT_14005ba34) + dVar38;
          auVar9._0_8_ = *(double *)(&DAT_14005fc10 + (ulonglong)(auVar43._0_4_ & 0x3f) * 8) *
                         dVar38 * (dVar38 * (dVar38 * DAT_14005ba3c + DAT_14005bab0) + DAT_14005ba4c
                                  ) +
                         *(double *)(&DAT_14005fc10 + (ulonglong)(auVar43._0_4_ & 0x3f) * 8);
          auVar9._8_8_ = 0;
          auVar47 = vpsrad_avx(auVar43,6);
          auVar47 = vpsllq_avx(auVar47,0x34);
          auVar47 = vpaddq_avx(auVar47,auVar9);
          return CONCAT44((int)((ulonglong)auVar9._0_8_ >> 0x20),(float)auVar47._0_8_) | uVar48;
        }
        auVar32._0_4_ = FUN_140040594(SUB84(dVar38,0),fVar8,(float)uVar48,DAT_14005ba08);
        auVar32._4_60_ = extraout_var_18;
        return auVar32._0_8_;
      }
      if (fVar5 == 0.0) {
        return 0x3f800000;
      }
      if (fVar8 == INFINITY) {
        if (-1 < (int)fVar36) {
          return 0x7f800000;
        }
        return 0;
      }
      if (fVar8 == -INFINITY) {
        uVar7 = 0;
        fVar8 = fVar36;
        if ((int)fVar36 < 0) {
          fVar8 = 0.0;
        }
        if (0 < (int)fVar36) {
          fVar8 = INFINITY;
        }
        if (((uint)fVar36 & 0x7f800000) < 0x4b000001) {
          uVar7 = vstmxcsr_avx();
          vldmxcsr_avx(uVar7 | 0x1f80);
          vldmxcsr_avx(uVar7);
          uVar7 = 0;
          if (((float)(int)ROUND(fVar36) == fVar36) &&
             (uVar7 = 0x80000000, ((int)ROUND(fVar36) & 1U) == 0)) {
            uVar7 = 0;
          }
        }
        return (ulonglong)(uVar7 | (uint)fVar8);
      }
    }
    else {
      if (0x7f800000 < (uint)fVar5) {
        if (0x7f800000 < (uint)fVar6) {
          if (fVar8 != -NAN) {
            auVar30._0_4_ =
                 FUN_140040594(fVar8,fVar36,(float)((uint)fVar8 | 0x400000),DAT_14005ba00);
            auVar30._4_60_ = extraout_var_16;
            return auVar30._0_8_;
          }
          auVar31._0_4_ = FUN_140040594(-NAN,fVar36,(float)((uint)fVar36 | 0x400000),DAT_14005ba00);
          auVar31._4_60_ = extraout_var_17;
          return auVar31._0_8_;
        }
        if (fVar8 == 1.0) {
          if (0x7fbfffff < (uint)fVar5) {
            return 0x3f800000;
          }
          auVar27._0_4_ = FUN_140040594(1.0,fVar36,1.0,DAT_14005b9fc);
          auVar27._4_60_ = extraout_var_13;
          return auVar27._0_8_;
        }
        auVar29._0_4_ = FUN_140040594(fVar36,fVar36,(float)((uint)fVar36 | 0x400000),DAT_14005b9fc);
        auVar29._4_60_ = extraout_var_15;
        return auVar29._0_8_;
      }
      if ((uint)fVar6 < 0x7f800001) {
        if (fVar6 == 1.0) {
          return 0x3f800000;
        }
        if (-1 < (int)fVar36) {
          if (0x3f7fffff < (uint)fVar6) {
            return 0x7f800000;
          }
          return 0;
        }
        uVar7 = 0;
        if ((uint)fVar6 < 0x3f800000) {
          uVar7 = 0x7f800000;
        }
        return (ulonglong)uVar7;
      }
    }
    auVar28._0_4_ = FUN_140040594(fVar8,fVar36,(float)((uint)fVar8 | 0x400000),DAT_14005b9f8);
    auVar28._4_60_ = extraout_var_14;
    return auVar28._0_8_;
  }
  fVar36 = in_ZMM1._0_4_;
  uVar48 = 0;
  fVar5 = ABS(fVar36);
  fVar6 = ABS(fVar8);
  if (0x7f7fffff < (uint)fVar5) {
    if (0x7f800000 < (uint)fVar5) {
      if (0x7f800000 < (uint)fVar6) {
        if (fVar8 != -NAN) {
          auVar18._0_4_ = FUN_140040594(fVar8,fVar36,(float)((uint)fVar8 | 0x400000),DAT_14005ba00);
          auVar18._4_60_ = extraout_var_05;
          return auVar18._0_8_;
        }
        auVar19._0_4_ = FUN_140040594(-NAN,fVar36,(float)((uint)fVar36 | 0x400000),DAT_14005ba00);
        auVar19._4_60_ = extraout_var_06;
        return auVar19._0_8_;
      }
      if (fVar8 == 1.0) {
        if (0x7fbfffff < (uint)fVar5) {
          return 0x3f800000;
        }
        auVar15._0_4_ = FUN_140040594(1.0,fVar36,1.0,DAT_14005b9fc);
        auVar15._4_60_ = extraout_var_02;
        return auVar15._0_8_;
      }
      auVar17._0_4_ = FUN_140040594(fVar8,fVar36,(float)((uint)fVar36 | 0x400000),DAT_14005b9fc);
      auVar17._4_60_ = extraout_var_04;
      return auVar17._0_8_;
    }
    if ((uint)fVar6 < 0x7f800001) {
      if (fVar6 == 1.0) {
        return 0x3f800000;
      }
      if ((int)fVar36 < 0) {
        if (fVar6 != 0.0) {
          uVar7 = 0;
          if ((uint)fVar6 < 0x3f800000) {
            uVar7 = 0x7f800000;
          }
          return (ulonglong)uVar7;
        }
      }
      else if ((uint)fVar6 < 0x3f800000) {
        return 0;
      }
      return 0x7f800000;
    }
LAB_14002f520:
    auVar16._0_4_ = FUN_140040594(fVar8,fVar36,(float)((uint)fVar8 | 0x400000),DAT_14005b9f8);
    auVar16._4_60_ = extraout_var_03;
    return auVar16._0_8_;
  }
  if ((uint)fVar5 < 0x3f800001) {
    if (fVar5 == 0.0) {
      if ((uint)fVar6 < 0x7f800001) {
        return 0x3f800000;
      }
      if (0x7fbfffff < (uint)fVar6) {
        return 0x3f800000;
      }
      auVar14._0_4_ = FUN_140040594(fVar8,fVar36,(float)((uint)fVar6 | 0x400000),DAT_14005b9f8);
      auVar14._4_60_ = extraout_var_01;
      return auVar14._0_8_;
    }
    if (fVar36 == 1.0) {
      if ((uint)ABS(fVar8) < 0x7f800001) {
        return in_ZMM0._0_8_;
      }
      auVar13._0_4_ = FUN_140040594(fVar8,1.0,(float)((uint)fVar8 | 0x400000),DAT_14005b9f8);
      auVar13._4_60_ = extraout_var_00;
      return auVar13._0_8_;
    }
  }
  if (0x7f7fffff < (uint)fVar6) {
    if (fVar5 == 0.0) {
      return 0x3f800000;
    }
    if (fVar8 == INFINITY) {
      if (-1 < (int)fVar36) {
        return 0x7f800000;
      }
      return 0;
    }
    if (fVar8 == -INFINITY) {
      uVar7 = 0;
      fVar8 = fVar36;
      if ((int)fVar36 < 0) {
        fVar8 = 0.0;
      }
      if (0 < (int)fVar36) {
        fVar8 = INFINITY;
      }
      if (((uint)fVar36 & 0x7f800000) < 0x4b000001) {
        uVar7 = 0;
        if (((float)(int)ROUND(fVar36) == fVar36) &&
           (uVar7 = 0x80000000, ((int)ROUND(fVar36) & 1U) == 0)) {
          uVar7 = 0;
        }
      }
      return (ulonglong)(uVar7 | (uint)fVar8);
    }
    goto LAB_14002f520;
  }
  auVar23._0_8_ = (double)fVar36;
  auVar23._8_8_ = (double)fVar8;
  uVar35 = (undefined4)((ulonglong)auVar23._8_8_ >> 0x20);
  if ((int)fVar8 < 0x3f880000) {
    if ((int)fVar8 < 1) {
      if (fVar6 == 0.0) {
        fVar5 = fVar36;
        if ((int)fVar36 < 0) {
          fVar5 = INFINITY;
        }
        fVar6 = 0.0;
        if ((int)fVar36 < 0) {
          fVar6 = INFINITY;
        }
        uVar7 = 0;
        if (0 < (int)fVar36) {
          fVar5 = 0.0;
        }
        if (((uint)fVar36 & 0x7f800000) < 0x4b000001) {
          uVar7 = 0;
          if ((float)(int)ROUND(fVar36) == fVar36) {
            if (((int)ROUND(fVar36) & 1U) == 0) {
              uVar7 = 0;
            }
            else {
              uVar7 = (uint)fVar8 & 0x80000000;
            }
          }
        }
        fVar5 = (float)(uVar7 | (uint)fVar5);
        uVar48 = (ulonglong)(uint)fVar5;
        if (fVar6 != 0.0) {
          auVar12._0_4_ = FUN_140040594(fVar5,fVar36,fVar5,DAT_14005b9f4);
          auVar12._4_60_ = extraout_var;
          uVar48 = auVar12._0_8_;
        }
        return uVar48;
      }
      if (((uint)fVar36 & 0x7f800000) < 0x4b000001) {
        if ((float)(int)ROUND(fVar36) != fVar36) {
          auVar22._0_4_ = FUN_140040594(SUB84(auVar23._0_8_,0),fVar36,-NAN,DAT_14005ba04);
          auVar22._4_60_ = extraout_var_09;
          return auVar22._0_8_;
        }
        if (((int)ROUND(fVar36) & 1U) != 0) {
          uVar48 = (ulonglong)DAT_14005ba5c;
        }
      }
    }
    auVar45._8_4_ = SUB84(auVar23._8_8_,0);
    auVar45._0_8_ = auVar23._8_8_;
    auVar45._16_48_ = in_ZMM3._16_48_;
    auVar45._12_4_ = uVar35;
    in_ZMM3._8_56_ = auVar45._8_56_;
    in_ZMM3._0_8_ = auVar23._8_8_ - DAT_14005ba4c;
    if ((ulonglong)ABS(in_ZMM3._0_8_) < (ulonglong)DAT_14005ba44) {
      dVar50 = in_ZMM3._0_8_ / (in_ZMM3._0_8_ + DAT_14005ba54);
      dVar38 = dVar50 + dVar50;
      dVar37 = dVar38 * dVar38;
      auVar46._8_4_ = SUB84(dVar37,0);
      auVar46._0_8_ = dVar37;
      auVar46._12_4_ = (int)((ulonglong)dVar37 >> 0x20);
      dVar42 = dVar37 * dVar37 * dVar38 * dVar37 * (auVar46._8_8_ * _UNK_14005ba78 + _UNK_14005ba88)
      ;
      fVar8 = SUB84(dVar42,0);
      dVar37 = in_ZMM3._0_8_ +
               ((dVar38 * dVar37 * (dVar37 * _DAT_14005ba70 + _DAT_14005ba80) + dVar42) -
               dVar50 * in_ZMM3._0_8_);
      goto LAB_14002effe;
    }
  }
  auVar39._8_4_ = SUB84(auVar23._8_8_,0);
  auVar39._0_8_ = auVar23._8_8_;
  auVar39._12_4_ = uVar35;
  auVar39 = auVar39 & _DAT_14005bad0;
  uVar7 = (auVar39._4_4_ >> 0xc) + (uint)((auVar39._0_8_ >> 0x2b & 1) != 0);
  auVar2._8_8_ = _UNK_14005bab8;
  auVar2._0_8_ = DAT_14005bab0;
  auVar1._4_56_ = in_ZMM3._8_56_;
  auVar1._0_4_ = SUB164(auVar39 | auVar2,0xc);
  dVar37 = ((double)((ulonglong)(uVar7 | 0x3fe00) << 0x2c) - SUB168(auVar39 | auVar2,0)) *
           *(double *)(&DAT_14005fe10 + (ulonglong)uVar7 * 8);
  dVar37 = dVar37 * dVar37 * (DAT_14005ba14 * dVar37 + DAT_14005bab0) + dVar37;
  fVar8 = SUB84(dVar37,0);
  dVar37 = ((double)(int)(((auVar1._0_8_ & 0xffffffff) >> 0x14) - _DAT_14005bac0) * DAT_14005ba1c +
           *(double *)(&DAT_14005bae0 + (ulonglong)uVar7 * 8)) - dVar37;
LAB_14002effe:
  auVar10._8_56_ = auVar23._8_56_;
  dVar37 = auVar23._0_8_ * dVar37;
  if (DAT_14005ba24 < dVar37) {
    auVar21._0_4_ =
         FUN_140040594(SUB84(dVar37,0),fVar8,(float)((uint)(float)uVar48 | 0x7f800000),DAT_14005ba10
                      );
    auVar21._4_60_ = extraout_var_08;
    return auVar21._0_8_;
  }
  if (DAT_14005ba2c < dVar37) {
    uVar7 = (uint)(dVar37 * _DAT_14005baa0);
    dVar37 = dVar37 - (double)(int)uVar7 * DAT_14005ba34;
    auVar10._0_8_ =
         (dVar37 * dVar37 * (DAT_14005ba3c * dVar37 + DAT_14005bab0) + dVar37) *
         *(double *)(&DAT_14005fc10 + (ulonglong)(uVar7 & 0x3f) * 8) +
         *(double *)(&DAT_14005fc10 + (ulonglong)(uVar7 & 0x3f) * 8);
    auVar11._4_60_ = auVar10._4_60_;
    auVar11._0_4_ =
         (float)(double)(((ulonglong)(uint)((int)uVar7 >> 6) << 0x34) + (longlong)auVar10._0_8_);
    return auVar11._0_8_ | uVar48;
  }
  auVar20._0_4_ = FUN_140040594(SUB84(dVar37,0),fVar8,(float)uVar48,DAT_14005ba08);
  auVar20._4_60_ = extraout_var_07;
  return auVar20._0_8_;
}

