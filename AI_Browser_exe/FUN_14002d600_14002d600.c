// FUN_14002d600 @ 14002d600

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_14002d600(double param_1)

{
  undefined1 auVar1 [16];
  uint uVar2;
  int iVar3;
  ulonglong uVar4;
  ulonglong uVar5;
  longlong lVar6;
  double dVar7;
  double dVar8;
  double dVar9;
  double dVar10;
  undefined1 in_ZMM0 [64];
  double dVar11;
  double dVar12;
  undefined1 auVar13 [16];
  double dVar14;
  undefined1 auVar15 [16];
  undefined1 auVar16 [16];
  undefined1 auVar17 [16];
  uint uVar18;
  undefined1 auVar19 [16];
  double dVar20;
  undefined1 auVar21 [16];
  double local_88;
  
  auVar15 = in_ZMM0._0_16_;
  dVar7 = in_ZMM0._0_8_;
  if (DAT_140073fbc != 0) {
    if ((DAT_14005a698 & (ulonglong)param_1) == 0) {
      dVar8 = 0.0;
      if ((DAT_14005a670 & (ulonglong)dVar7) == DAT_14005a670) {
        dVar8 = dVar7;
      }
      if ((DAT_14005a6a0 & (ulonglong)dVar8) == 0) {
        return;
      }
      if ((DAT_14005a6a0 & (ulonglong)dVar8 & _DAT_14005a6c0) != 0) {
        return;
      }
      goto LAB_14002eb90;
    }
    if (param_1 == DAT_14005a688) {
      dVar8 = 0.0;
      if ((DAT_14005a670 & (ulonglong)dVar7) == DAT_14005a670) {
        dVar8 = dVar7;
      }
      if ((DAT_14005a6a0 & (ulonglong)dVar8) == 0) {
        return;
      }
      goto LAB_14002eb90;
    }
    local_88 = DAT_14005a690;
    if ((double)((ulonglong)DAT_14005a660 & (ulonglong)dVar7) != DAT_14005a660) {
      if (dVar7 == DAT_14005a688) {
        dVar8 = 0.0;
        if ((DAT_14005a670 & (ulonglong)param_1) == DAT_14005a670) {
          dVar8 = param_1;
        }
        if ((DAT_14005a6a0 & (ulonglong)dVar8) == 0) {
          return;
        }
        if ((DAT_14005a6a0 & (ulonglong)dVar8 & _DAT_14005a6c0) != 0) {
          return;
        }
        goto LAB_14002ebe0;
      }
      if (dVar7 != DAT_14005a690) {
        if ((DAT_14005a670 & (ulonglong)dVar7) == DAT_14005a670) goto code_r0x00014002ea45;
        if (DAT_14005a650 < (longlong)(DAT_14005a670 & (ulonglong)param_1)) goto LAB_14002e910;
        if ((longlong)(DAT_14005a670 & (ulonglong)param_1) < DAT_14005a658) {
          return;
        }
LAB_14002e2f6:
        auVar17 = vpsrlq_avx(auVar15,0x34);
        uVar4 = auVar15._0_8_;
        auVar19._8_8_ = _UNK_14005a7a8;
        auVar19._0_8_ = _DAT_14005a7a0;
        auVar19 = vpsubq_avx(auVar17,auVar19);
        auVar19 = vcvtdq2pd_avx(auVar19);
        auVar15 = vpand_avx(auVar15,_DAT_14005a790);
        dVar8 = auVar19._0_8_;
        if (dVar8 == DAT_14005a880) {
          auVar17._8_8_ = _UNK_14005a7f8;
          auVar17._0_8_ = DAT_14005a7f0;
          auVar15 = vpor_avx(auVar15,auVar17);
          auVar16._8_8_ = 0;
          auVar16._0_8_ = auVar15._0_8_ - DAT_14005a7f0;
          auVar15 = vpand_avx(auVar16,_DAT_14005a790);
          uVar4 = auVar15._0_8_;
          auVar19 = vpsrlq_avx(auVar16,0x34);
          auVar1._4_12_ = _UNK_14005a894;
          auVar1._0_4_ = _DAT_14005a890;
          auVar19 = vpsubd_avx(auVar19,auVar1);
          auVar19 = vcvtdq2pd_avx(auVar19);
          dVar8 = auVar19._0_8_;
        }
        uVar4 = (uVar4 & _DAT_14005a708) + (uVar4 & _DAT_14005a710) * 2;
        uVar5 = uVar4 >> 0x2c;
        auVar15 = vpor_avx(auVar15,_DAT_14005a800);
        auVar13._8_8_ = 0;
        auVar13._0_8_ = uVar4;
        auVar19 = vpor_avx(auVar13,_DAT_14005a800);
        dVar20 = auVar19._0_8_ - auVar15._0_8_;
        dVar14 = dVar20 * *(double *)(&DAT_14005a8c0 + uVar5 * 8);
        dVar20 = dVar20 * *(double *)(&DAT_14005b0d0 + uVar5 * 8);
        dVar11 = dVar14 + dVar20;
        dVar14 = (dVar8 * DAT_14005a7d0 -
                 (dVar11 * dVar11 *
                  (dVar11 * (dVar11 * (dVar11 * (dVar11 * (dVar11 * DAT_14005a870 + DAT_14005a860) +
                                                DAT_14005a850) + DAT_14005a840) + DAT_14005a830) +
                  DAT_14005a820) + (dVar14 - dVar11) + dVar20)) +
                 *(double *)(&DAT_14005ed40 + uVar5 * 8);
        dVar20 = dVar14 - dVar11;
        dVar9 = dVar8 * DAT_14005a7c0 + *(double *)(&DAT_14005e530 + uVar5 * 8);
        dVar8 = dVar9 + dVar20;
        dVar10 = (double)((ulonglong)dVar8 & _DAT_14005a720);
        dVar12 = (double)((ulonglong)param_1 & _DAT_14005a720);
        dVar8 = (dVar9 - dVar8) + dVar20 + (dVar14 - (dVar11 + dVar20)) + (dVar8 - dVar10);
        dVar8 = (param_1 - dVar12) * dVar8 + (param_1 - dVar12) * dVar10 + dVar8 * dVar12;
        dVar11 = dVar10 * dVar12 + dVar8;
        dVar14 = dVar11 * DAT_14005b950;
        if (dVar14 <= DAT_14005b930) {
          if (dVar14 < DAT_14005b940) {
            local_88 = (double)(DAT_14005b900 | (ulonglong)local_88);
            goto LAB_14002eb40;
          }
          auVar21._8_8_ = 0;
          auVar21._0_8_ = dVar14;
          auVar19 = vcvtpd2dq_avx(auVar21);
          auVar15 = vcvtdq2pd_avx(auVar19);
          uVar18 = auVar19._0_4_ & 0x3f;
          uVar4 = (ulonglong)uVar18;
          uVar2 = (int)(auVar19._0_4_ - uVar18) >> 6;
          dVar8 = -(auVar15._0_8_ * DAT_14005b960) + dVar11 + auVar15._0_8_ * DAT_14005b970 +
                  (dVar10 * dVar12 - dVar11) + dVar8;
          uVar18 = 0;
          if ((int)uVar2 <= (int)DAT_14005b8e0) {
            uVar18 = uVar2;
          }
          dVar8 = (dVar8 * (dVar8 * (dVar8 * (dVar8 * (dVar8 * DAT_14005b980 + DAT_14005b990) +
                                             DAT_14005b9a0) + DAT_14005b9b0) + DAT_14005b9c0) +
                  DAT_14005a7f0) * dVar8;
          dVar8 = dVar8 * *(double *)(&DAT_14005f550 + uVar4 * 8) +
                  dVar8 * *(double *)(&DAT_14005f750 + uVar4 * 8) +
                  *(double *)(&DAT_14005f750 + uVar4 * 8) + *(double *)(&DAT_14005f550 + uVar4 * 8);
          if ((ulonglong)uVar2 + 0x3ff << 0x34 != DAT_14005a770) {
            if (uVar18 == 0) {
              return;
            }
            uVar2 = 0;
            if (DAT_14005a7f0 <= dVar8) {
              uVar2 = uVar18;
            }
            if (uVar2 == DAT_14005b8e0) {
              return;
            }
            dVar14 = DAT_14005b910;
            if ((longlong)dVar11 <= DAT_14005b920) {
              iVar3 = uVar18 + 0x432;
              if (iVar3 < 0) {
                iVar3 = 0;
              }
              dVar14 = dVar8 * (double)(1L << ((byte)iVar3 & 0x3f));
            }
            FUN_140040460(dVar7,param_1,(ulonglong)dVar14 | (ulonglong)local_88,DAT_14005a63c);
            return;
          }
          if (dVar8 < DAT_14005a7f0) {
            return;
          }
        }
        local_88 = (double)(DAT_14005a770 | (ulonglong)local_88);
LAB_14002eb40:
        iVar3 = DAT_14005a638;
        if ((DAT_14005a698 & (ulonglong)local_88) != 0) {
          iVar3 = DAT_14005a640;
        }
        FUN_140040460(dVar7,param_1,(ulonglong)local_88,iVar3);
        return;
      }
      goto LAB_14002e960;
    }
    if (DAT_14005a650 < (longlong)(DAT_14005a670 & (ulonglong)param_1)) {
LAB_14002e910:
      if ((DAT_14005a670 & (ulonglong)dVar7) == DAT_14005a670) goto code_r0x00014002ea45;
      if ((DAT_14005a698 & (ulonglong)dVar7) == 0) goto LAB_14002e960;
      if (dVar7 != DAT_14005a6c8) {
        if ((longlong)((ulonglong)dVar7 & DAT_14005a698) < (longlong)DAT_14005a688) {
          local_88 = 0.0;
          if (((ulonglong)DAT_14005a660 & (ulonglong)param_1) != 0) {
            local_88 = DAT_14005a680;
          }
        }
        else {
          local_88 = 0.0;
          if (((ulonglong)DAT_14005a660 & (ulonglong)param_1) == 0) {
            local_88 = DAT_14005a680;
          }
        }
        dVar8 = 0.0;
        if ((DAT_14005a670 & (ulonglong)param_1) == DAT_14005a670) {
          dVar8 = param_1;
        }
        if ((DAT_14005a6a0 & (ulonglong)dVar8) == 0) {
          if (dVar8 != 0.0) {
            return;
          }
          goto LAB_14002eb40;
        }
        goto LAB_14002ebe0;
      }
LAB_14002e870:
      dVar8 = 0.0;
      if ((DAT_14005a670 & (ulonglong)param_1) == DAT_14005a670) {
        dVar8 = param_1;
      }
    }
    else {
      uVar4 = DAT_14005a698 & (ulonglong)param_1;
      lVar6 = (uVar4 >> ((byte)DAT_14005a6d8 & 0x3f)) - _DAT_14005a6e0;
      if (lVar6 < 0) {
LAB_14002e8c0:
        if ((DAT_14005a670 & (ulonglong)dVar7) == DAT_14005a670) goto code_r0x00014002ea45;
        if (dVar7 != DAT_14005a6d0) {
          FUN_140040460(dVar7,param_1,DAT_14005a6b0,DAT_14005a634);
          return;
        }
      }
      else {
        if (lVar6 <= DAT_14005a6f0) {
          if ((DAT_14005a6f8 >> ((byte)lVar6 & 0x3f) & uVar4) != 0) goto LAB_14002e8c0;
          if ((DAT_14005a700 >> ((byte)lVar6 & 0x3f) & uVar4) != 0) {
            local_88 = DAT_14005a660;
          }
        }
        if (dVar7 != DAT_14005a6d0) {
          if (dVar7 == DAT_14005a6c8) goto LAB_14002e870;
          if ((DAT_14005a670 & (ulonglong)dVar7) != DAT_14005a670) {
            auVar15._8_8_ = 0;
            auVar15._0_8_ = DAT_14005a698 & (ulonglong)dVar7;
            goto LAB_14002e2f6;
          }
code_r0x00014002ea45:
          if ((DAT_14005a6a0 & (ulonglong)dVar7) != 0) {
LAB_14002eb90:
            dVar11 = (double)((ulonglong)dVar7 | _DAT_14005a6c0);
            dVar8 = 0.0;
            if ((DAT_14005a670 & (ulonglong)param_1) == DAT_14005a670) {
              dVar8 = param_1;
            }
            if ((DAT_14005a6a0 & (ulonglong)dVar8) == 0) {
              FUN_140040460(dVar7,param_1,(ulonglong)dVar11,DAT_14005a628);
            }
            else {
              dVar8 = param_1;
              if (dVar11 != DAT_14005a6a8) {
                dVar14 = param_1;
                if (param_1 == DAT_14005a6a8) {
                  dVar14 = dVar11;
                }
                if (((ulonglong)dVar14 & (ulonglong)DAT_14005a660) != 0) {
                  dVar14 = dVar11;
                }
                dVar8 = dVar11;
                if (((ulonglong)dVar11 & (ulonglong)DAT_14005a660) != 0) {
                  dVar8 = dVar14;
                }
              }
              FUN_140040460(dVar7,param_1,(ulonglong)dVar8 | _DAT_14005a6c0,DAT_14005a630);
            }
            return;
          }
          dVar8 = 0.0;
          if ((DAT_14005a670 & (ulonglong)param_1) == DAT_14005a670) {
            dVar8 = param_1;
          }
          goto joined_r0x00014002e9f6;
        }
      }
LAB_14002e960:
      if ((DAT_14005a670 & (ulonglong)param_1) != DAT_14005a670) {
        if (((ulonglong)DAT_14005a660 & (ulonglong)param_1) == 0) {
          return;
        }
        FUN_140040460(dVar7,param_1,(ulonglong)DAT_14005a680 | (ulonglong)local_88,DAT_14005a624);
        return;
      }
      if (param_1 == DAT_14005a678) {
        return;
      }
      dVar8 = param_1;
      if (param_1 == DAT_14005a680) {
        return;
      }
    }
joined_r0x00014002e9f6:
    if ((DAT_14005a6a0 & (ulonglong)dVar8) == 0) {
      return;
    }
LAB_14002ebe0:
    FUN_140040460(dVar7,param_1,(ulonglong)param_1 | _DAT_14005a6c0,DAT_14005a62c);
    return;
  }
  if ((DAT_14005a698 & (ulonglong)param_1) == 0) {
    dVar8 = 0.0;
    if ((DAT_14005a670 & (ulonglong)dVar7) == DAT_14005a670) {
      dVar8 = dVar7;
    }
    if ((DAT_14005a6a0 & (ulonglong)dVar8) == 0) {
      return;
    }
    if ((DAT_14005a6a0 & (ulonglong)dVar8 & _DAT_14005a6c0) != 0) {
      return;
    }
    goto LAB_14002eb90;
  }
  if (param_1 == DAT_14005a688) {
    dVar8 = 0.0;
    if ((DAT_14005a670 & (ulonglong)dVar7) == DAT_14005a670) {
      dVar8 = dVar7;
    }
    if ((DAT_14005a6a0 & (ulonglong)dVar8) == 0) {
      return;
    }
    goto LAB_14002e140;
  }
  local_88 = DAT_14005a690;
  if ((double)((ulonglong)DAT_14005a660 & (ulonglong)dVar7) != DAT_14005a660) {
    if (dVar7 == DAT_14005a688) {
      dVar8 = 0.0;
      if ((DAT_14005a670 & (ulonglong)param_1) == DAT_14005a670) {
        dVar8 = param_1;
      }
      if ((DAT_14005a6a0 & (ulonglong)dVar8) == 0) {
        return;
      }
      if ((DAT_14005a6a0 & (ulonglong)dVar8 & _DAT_14005a6c0) != 0) {
        return;
      }
      goto LAB_14002e190;
    }
    if (dVar7 != DAT_14005a690) {
      if ((DAT_14005a670 & (ulonglong)dVar7) == DAT_14005a670) goto code_r0x00014002dfe5;
      if (DAT_14005a650 < (longlong)(DAT_14005a670 & (ulonglong)param_1)) goto LAB_14002ded0;
      dVar8 = dVar7;
      if ((longlong)(DAT_14005a670 & (ulonglong)param_1) < DAT_14005a658) {
        return;
      }
LAB_14002d6e5:
      dVar20 = (double)(int)(((ulonglong)dVar8 >> 0x34) - _DAT_14005a7a0);
      dVar14 = (double)((ulonglong)dVar8 & (ulonglong)DAT_14005a790);
      dVar11 = dVar8;
      if (dVar20 == DAT_14005a880) {
        dVar14 = (double)((ulonglong)dVar14 | (ulonglong)DAT_14005a7f0) - DAT_14005a7f0;
        dVar11 = (double)((ulonglong)dVar14 & (ulonglong)DAT_14005a790);
        dVar20 = (double)(int)((uint)((ulonglong)dVar14 >> 0x34) - _DAT_14005a890);
        dVar14 = dVar11;
      }
      uVar4 = ((ulonglong)dVar11 & _DAT_14005a708) + ((ulonglong)dVar11 & _DAT_14005a710) * 2;
      uVar5 = uVar4 >> 0x2c;
      dVar14 = (double)((ulonglong)dVar14 | (ulonglong)DAT_14005a800);
      dVar11 = (double)(uVar4 | (ulonglong)DAT_14005a800);
      if ((double)((ulonglong)(dVar8 - DAT_14005a7f0) & _DAT_14005a8b0) < _DAT_14005a8a0) {
        dVar14 = dVar11 - dVar14;
        dVar10 = (double)((ulonglong)
                          (dVar14 * (*(double *)(&DAT_14005a8c0 + uVar5 * 8) +
                                    *(double *)(&DAT_14005b0d0 + uVar5 * 8))) & _DAT_14005a720);
        dVar12 = (dVar14 - dVar10 * dVar11) *
                 (*(double *)(&DAT_14005a8c0 + uVar5 * 8) + *(double *)(&DAT_14005b0d0 + uVar5 * 8))
        ;
        dVar9 = dVar12 + dVar10;
        dVar8 = dVar9 * dVar9;
        dVar11 = dVar10 * dVar10 * DAT_14005a820;
        dVar14 = dVar10 + dVar11;
        dVar11 = (DAT_14005a7d0 * dVar20 + *(double *)(&DAT_14005ed40 + uVar5 * 8)) -
                 ((DAT_14005a840 * dVar9 + DAT_14005a830) * dVar9 * dVar8 +
                  ((DAT_14005a870 * dVar9 + DAT_14005a860) * dVar9 + DAT_14005a850) * dVar9 *
                  dVar8 * dVar8 + (dVar10 - dVar14) + dVar11 +
                 dVar10 * dVar12 + dVar12 * dVar12 * DAT_14005a820 + dVar12);
        dVar12 = dVar11 - dVar14;
        dVar8 = *(double *)(&DAT_14005e530 + uVar5 * 8) + DAT_14005a7c0 * dVar20;
      }
      else {
        dVar11 = dVar11 - dVar14;
        dVar12 = dVar11 * *(double *)(&DAT_14005a8c0 + uVar5 * 8);
        dVar11 = dVar11 * *(double *)(&DAT_14005b0d0 + uVar5 * 8);
        dVar14 = dVar12 + dVar11;
        dVar8 = dVar14 * dVar14;
        dVar11 = *(double *)(&DAT_14005ed40 + uVar5 * 8) +
                 (DAT_14005a7d0 * dVar20 -
                 ((DAT_14005a830 * dVar14 + DAT_14005a820) * dVar8 +
                  ((DAT_14005a860 * dVar14 + DAT_14005a850) * dVar14 + DAT_14005a840) *
                  dVar8 * dVar8 + dVar11 + (dVar12 - dVar14)));
        dVar12 = dVar11 - dVar14;
        dVar8 = *(double *)(&DAT_14005e530 + uVar5 * 8) + DAT_14005a7c0 * dVar20;
      }
      dVar9 = dVar8 + dVar12;
      dVar10 = (double)((ulonglong)dVar9 & _DAT_14005a720);
      dVar20 = (double)((ulonglong)param_1 & _DAT_14005a720);
      dVar8 = (dVar8 - dVar9) + dVar12 + (dVar11 - (dVar14 + dVar12)) + (dVar9 - dVar10);
      dVar11 = (param_1 - dVar20) * dVar8 + (param_1 - dVar20) * dVar10 + dVar8 * dVar20;
      dVar8 = dVar10 * dVar20 + dVar11;
      dVar14 = DAT_14005b950 * dVar8;
      if (dVar14 <= DAT_14005b930) {
        if (dVar14 < DAT_14005b940) {
          local_88 = (double)(DAT_14005b900 | (ulonglong)local_88);
          goto LAB_14002e0f0;
        }
        uVar18 = (uint)dVar14;
        uVar4 = (ulonglong)(uVar18 & 0x3f);
        uVar2 = (int)(uVar18 - (uVar18 & 0x3f)) >> 6;
        dVar14 = (dVar8 - DAT_14005b960 * (double)(int)uVar18) + (double)(int)uVar18 * DAT_14005b970
                 + (dVar10 * dVar20 - dVar8) + dVar11;
        dVar11 = dVar14 * dVar14 * dVar14;
        dVar11 = (DAT_14005b9c0 * dVar14 + DAT_14005a7f0) * dVar14 +
                 (DAT_14005b9a0 * dVar14 + DAT_14005b9b0) * dVar11 +
                 (DAT_14005b980 * dVar14 + DAT_14005b990) * dVar14 * dVar14 * dVar11;
        uVar18 = 0;
        if ((int)uVar2 <= (int)DAT_14005b8e0) {
          uVar18 = uVar2;
        }
        dVar11 = *(double *)(&DAT_14005f550 + uVar4 * 8) * dVar11 +
                 *(double *)(&DAT_14005f750 + uVar4 * 8) * dVar11 +
                 *(double *)(&DAT_14005f750 + uVar4 * 8) + *(double *)(&DAT_14005f550 + uVar4 * 8);
        if ((ulonglong)uVar2 + 0x3ff << 0x34 != DAT_14005a770) {
          if (uVar18 == 0) {
            return;
          }
          uVar2 = 0;
          if (DAT_14005a7f0 <= dVar11) {
            uVar2 = uVar18;
          }
          if (uVar2 == DAT_14005b8e0) {
            return;
          }
          dVar14 = DAT_14005b910;
          if ((longlong)dVar8 <= DAT_14005b920) {
            iVar3 = uVar18 + 0x432;
            if (iVar3 < 0) {
              iVar3 = 0;
            }
            dVar14 = dVar11 * (double)(1L << ((byte)iVar3 & 0x3f));
          }
          FUN_140040460(dVar7,param_1,(ulonglong)dVar14 | (ulonglong)local_88,DAT_14005a63c);
          return;
        }
        if (dVar11 < DAT_14005a7f0) {
          return;
        }
      }
      local_88 = (double)(DAT_14005a770 | (ulonglong)local_88);
LAB_14002e0f0:
      iVar3 = DAT_14005a638;
      if ((DAT_14005a698 & (ulonglong)local_88) != 0) {
        iVar3 = DAT_14005a640;
      }
      FUN_140040460(dVar7,param_1,(ulonglong)local_88,iVar3);
      return;
    }
    goto LAB_14002df20;
  }
  if (DAT_14005a650 < (longlong)(DAT_14005a670 & (ulonglong)param_1)) {
LAB_14002ded0:
    if ((DAT_14005a670 & (ulonglong)dVar7) == DAT_14005a670) goto code_r0x00014002dfe5;
    if ((DAT_14005a698 & (ulonglong)dVar7) == 0) goto LAB_14002df20;
    if (dVar7 != DAT_14005a6c8) {
      if ((longlong)((ulonglong)dVar7 & DAT_14005a698) < (longlong)DAT_14005a688) {
        local_88 = 0.0;
        if (((ulonglong)DAT_14005a660 & (ulonglong)param_1) != 0) {
          local_88 = DAT_14005a680;
        }
      }
      else {
        local_88 = 0.0;
        if (((ulonglong)DAT_14005a660 & (ulonglong)param_1) == 0) {
          local_88 = DAT_14005a680;
        }
      }
      dVar8 = 0.0;
      if ((DAT_14005a670 & (ulonglong)param_1) == DAT_14005a670) {
        dVar8 = param_1;
      }
      if ((DAT_14005a6a0 & (ulonglong)dVar8) == 0) {
        if (dVar8 != 0.0) {
          return;
        }
        goto LAB_14002e0f0;
      }
      goto LAB_14002e190;
    }
LAB_14002de30:
    dVar8 = 0.0;
    if ((DAT_14005a670 & (ulonglong)param_1) == DAT_14005a670) {
      dVar8 = param_1;
    }
  }
  else {
    uVar4 = DAT_14005a698 & (ulonglong)param_1;
    lVar6 = (uVar4 >> ((byte)DAT_14005a6d8 & 0x3f)) - _DAT_14005a6e0;
    if (lVar6 < 0) {
LAB_14002de80:
      if ((DAT_14005a670 & (ulonglong)dVar7) == DAT_14005a670) goto code_r0x00014002dfe5;
      if (dVar7 != DAT_14005a6d0) {
        FUN_140040460(dVar7,param_1,DAT_14005a6b0,DAT_14005a634);
        return;
      }
    }
    else {
      dVar8 = (double)(DAT_14005a698 & (ulonglong)dVar7);
      if (lVar6 <= DAT_14005a6f0) {
        if ((DAT_14005a6f8 >> ((byte)lVar6 & 0x3f) & uVar4) != 0) goto LAB_14002de80;
        if ((DAT_14005a700 >> ((byte)lVar6 & 0x3f) & uVar4) != 0) {
          local_88 = DAT_14005a660;
        }
      }
      if (dVar7 != DAT_14005a6d0) {
        if (dVar7 == DAT_14005a6c8) goto LAB_14002de30;
        if ((DAT_14005a670 & (ulonglong)dVar7) != DAT_14005a670) goto LAB_14002d6e5;
code_r0x00014002dfe5:
        if ((DAT_14005a6a0 & (ulonglong)dVar7) != 0) {
LAB_14002e140:
          dVar11 = (double)((ulonglong)dVar7 | _DAT_14005a6c0);
          dVar8 = 0.0;
          if ((DAT_14005a670 & (ulonglong)param_1) == DAT_14005a670) {
            dVar8 = param_1;
          }
          if ((DAT_14005a6a0 & (ulonglong)dVar8) == 0) {
            FUN_140040460(dVar7,param_1,(ulonglong)dVar11,DAT_14005a628);
            return;
          }
          dVar8 = param_1;
          if (dVar11 != DAT_14005a6a8) {
            dVar14 = param_1;
            if (param_1 == DAT_14005a6a8) {
              dVar14 = dVar11;
            }
            if (((ulonglong)dVar14 & (ulonglong)DAT_14005a660) != 0) {
              dVar14 = dVar11;
            }
            dVar8 = dVar11;
            if (((ulonglong)dVar11 & (ulonglong)DAT_14005a660) != 0) {
              dVar8 = dVar14;
            }
          }
          FUN_140040460(dVar7,param_1,(ulonglong)dVar8 | _DAT_14005a6c0,DAT_14005a630);
          return;
        }
        dVar8 = 0.0;
        if ((DAT_14005a670 & (ulonglong)param_1) == DAT_14005a670) {
          dVar8 = param_1;
        }
        goto joined_r0x00014002dfb5;
      }
    }
LAB_14002df20:
    if ((DAT_14005a670 & (ulonglong)param_1) != DAT_14005a670) {
      if (((ulonglong)DAT_14005a660 & (ulonglong)param_1) == 0) {
        return;
      }
LAB_14002df60:
      FUN_140040460(dVar7,param_1,(ulonglong)DAT_14005a680 | (ulonglong)local_88,DAT_14005a624);
      return;
    }
    dVar8 = param_1;
    if (param_1 == DAT_14005a678) goto LAB_14002df60;
  }
joined_r0x00014002dfb5:
  if ((DAT_14005a6a0 & (ulonglong)dVar8) == 0) {
    return;
  }
LAB_14002e190:
  FUN_140040460(dVar7,param_1,(ulonglong)param_1 | _DAT_14005a6c0,DAT_14005a62c);
  return;
}

