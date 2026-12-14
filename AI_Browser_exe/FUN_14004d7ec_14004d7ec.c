// FUN_14004d7ec @ 14004d7ec

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined8
FUN_14004d7ec(uint *param_1,int param_2,uint param_3,undefined4 *param_4,char *param_5,
             rsize_t param_6)

{
  uint *puVar1;
  byte bVar2;
  sbyte sVar3;
  undefined4 uVar4;
  errno_t eVar5;
  uint uVar6;
  int iVar7;
  uint uVar8;
  ulonglong uVar9;
  ulong *puVar10;
  longlong lVar11;
  byte bVar12;
  char cVar13;
  ulonglong uVar14;
  ulonglong uVar15;
  uint uVar16;
  ulonglong uVar17;
  char *pcVar18;
  uint uVar19;
  int iVar20;
  char *pcVar21;
  uint uVar22;
  uint uVar23;
  uint uVar24;
  uint uVar25;
  undefined8 uVar26;
  bool bVar27;
  double dVar28;
  undefined1 auStackY_828 [32];
  uint local_7f4;
  uint local_7f0;
  undefined8 local_7e8;
  uint local_7e0;
  uint *local_7d8;
  uint *local_7d0;
  uint local_7c8;
  uint local_7c4;
  uint local_7c0;
  uint local_7bc;
  uint local_7b8 [2];
  char local_7b0;
  uint local_7a8 [2];
  char *local_7a0;
  uint *local_798;
  undefined4 *local_790;
  uint local_788;
  undefined8 local_784;
  uint local_5b8;
  uint local_5b4 [115];
  uint local_3e8;
  uint local_3e4 [115];
  uint local_218;
  uint local_214 [115];
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStackY_828;
  local_7a0 = param_5;
  local_7d8 = param_1;
  local_7c4 = param_3;
  local_790 = param_4;
  fegetenv(local_7b8);
  uVar26 = 1;
  local_7b0 = ((byte)local_7b8[0] & 0x1f) != 0x1f;
  if ((bool)local_7b0) {
    feholdexcept((undefined8 *)local_7b8);
  }
  puVar1 = local_7d8;
  *(char **)(param_4 + 2) = param_5;
  uVar4 = 0x20;
  if ((longlong)local_7d8 < 0) {
    uVar4 = 0x2d;
  }
  *param_4 = uVar4;
  _controlfp_s(local_7a8,0,0);
  uVar9 = (ulonglong)puVar1 >> 0x34 & 0x7ff;
  if (uVar9 == 0) {
    if ((((ulonglong)puVar1 & 0xfffffffffffff) != 0) && ((local_7a8[0] & 0x1000000) == 0)) {
LAB_14004d982:
      local_7d8 = (uint *)((ulonglong)puVar1 & 0x7fffffffffffffff);
      local_7bc = 0x8001f;
      _controlfp_s(&local_7c0,0,0);
      _controlfp_s((uint *)&local_7e8,0x8001f,local_7bc);
      local_7c8 = param_2 + 1;
      local_7d0 = local_7d8;
      uVar9 = (ulonglong)local_7d8 >> 0x34 & 0x7ff;
      uVar17 = (-(ulonglong)(uVar9 != 0) & 0x10000000000000) +
               ((ulonglong)local_7d8 & 0xfffffffffffff);
      uVar24 = (2 - (uint)(uVar9 != 0)) + ((uint)((ulonglong)local_7d8 >> 0x34) & 0x7ff);
      dVar28 = FUN_140050db0();
      dVar28 = ceil(dVar28);
      uVar6 = -(uint)(((int)dVar28 + 0x80000001U & 0xfffffffe) != 0) & (int)dVar28;
      uVar19 = (uint)(uVar17 >> 0x20);
      local_784 = uVar17;
      uVar25 = (uint)(uVar19 != 0);
      uVar16 = uVar25 + 1;
      if (uVar24 < 0x434) {
        if (uVar24 == 0x36) {
LAB_14004ddcf:
          local_7e8 = (uint *)((ulonglong)local_7e8._4_4_ << 0x20);
          puVar1 = (uint *)((longlong)&local_784 + (ulonglong)(-(uint)(uVar19 != 0) & 4));
          iVar7 = 0x1f;
          bVar27 = *puVar1 == 0;
          if (!bVar27) {
            for (; *puVar1 >> iVar7 == 0; iVar7 = iVar7 + -1) {
            }
          }
          if (bVar27) {
            iVar7 = 0;
          }
          else {
            iVar7 = iVar7 + 1;
          }
          uVar25 = (iVar7 == 0x20) + uVar16;
          if (uVar25 < 0x74) {
            uVar19 = uVar25 - 1;
            while (uVar19 != 0xffffffff) {
              uVar23 = uVar19 - 1;
              if (uVar19 < uVar16) {
                iVar7 = *(int *)((longlong)&local_784 + (ulonglong)uVar19 * 4);
              }
              else {
                iVar7 = 0;
              }
              if (uVar23 < uVar16) {
                uVar8 = *(uint *)((longlong)&local_784 + (ulonglong)uVar23 * 4);
              }
              else {
                uVar8 = 0;
              }
              *(uint *)((longlong)&local_784 + (ulonglong)uVar19 * 4) = uVar8 >> 0x1f | iVar7 * 2;
              uVar19 = uVar23;
            }
          }
          else {
            uVar25 = 0;
          }
          uVar16 = 0x435 - uVar24 >> 5;
          local_788 = uVar25;
          FUN_140028d10((undefined1 (*) [32])local_3e4,0,(ulonglong)uVar16 * 4);
          local_3e4[uVar16] = 1 << ((byte)(0x435 - uVar24) & 0x1f);
        }
        else {
          local_3e4[1] = 0x100000;
          local_3e4[0] = 0;
          local_3e8 = 2;
          if (uVar19 == 0) goto LAB_14004ddcf;
          uVar9 = 0;
          do {
            if (local_3e4[uVar9] != *(uint *)((longlong)&local_784 + uVar9 * 4)) goto LAB_14004ddcf;
            uVar25 = (int)uVar9 + 1;
            uVar9 = (ulonglong)uVar25;
          } while (uVar25 != 2);
          local_7e8 = (uint *)((ulonglong)local_7e8._4_4_ << 0x20);
          iVar7 = 0x1f;
          if (uVar19 != 0) {
            for (; uVar19 >> iVar7 == 0; iVar7 = iVar7 + -1) {
            }
          }
          if (uVar19 == 0) {
            iVar7 = 0;
          }
          else {
            iVar7 = iVar7 + 1;
          }
          uVar25 = (0x20U - iVar7 < 2) + uVar16;
          if (uVar25 < 0x74) {
            uVar19 = uVar25 - 1;
            while (uVar19 != 0xffffffff) {
              uVar23 = uVar19 - 1;
              if (uVar19 < uVar16) {
                iVar7 = *(int *)((longlong)&local_784 + (ulonglong)uVar19 * 4);
              }
              else {
                iVar7 = 0;
              }
              if (uVar23 < uVar16) {
                uVar8 = *(uint *)((longlong)&local_784 + (ulonglong)uVar23 * 4);
              }
              else {
                uVar8 = 0;
              }
              *(uint *)((longlong)&local_784 + (ulonglong)uVar19 * 4) = uVar8 >> 0x1e | iVar7 * 4;
              uVar19 = uVar23;
            }
          }
          else {
            uVar25 = 0;
          }
          uVar16 = 0x436 - uVar24 >> 5;
          local_788 = uVar25;
          FUN_140028d10((undefined1 (*) [32])local_3e4,0,(ulonglong)uVar16 * 4);
          local_3e4[uVar16] = 1 << ((byte)(0x436 - uVar24) & 0x1f);
        }
        local_3e8 = uVar16 + 1;
        uVar9 = (ulonglong)local_3e8 << 2;
        local_5b8 = local_3e8;
        uVar16 = 0;
        if ((ulonglong)local_3e8 != 0) {
          if (uVar9 < 0x1cd) {
            FUN_140027850((undefined8 *)local_5b4,(undefined8 *)local_3e4,uVar9);
            uVar16 = local_5b8;
          }
          else {
            FUN_140028d10((undefined1 (*) [32])local_5b4,0,0x1cc);
            puVar10 = __doserrno();
            *puVar10 = 0x22;
            FUN_14002d030();
            uVar16 = local_5b8;
          }
        }
      }
      else {
        local_3e4[1] = 0x100000;
        local_3e4[0] = 0;
        local_3e8 = 2;
        if (uVar19 == 0) {
LAB_14004db93:
          local_7e8 = (uint *)((ulonglong)local_7e8._4_4_ << 0x20);
          uVar23 = uVar24 - 0x433 & 0x1f;
          uVar19 = uVar24 - 0x433 >> 5;
          sVar3 = (sbyte)uVar23;
          bVar12 = 0x20 - sVar3;
          uVar24 = (int)(1L << (bVar12 & 0x3f)) - 1;
          puVar1 = (uint *)((longlong)&local_784 + (ulonglong)uVar25 * 4);
          iVar7 = 0x1f;
          bVar27 = *puVar1 == 0;
          if (!bVar27) {
            for (; *puVar1 >> iVar7 == 0; iVar7 = iVar7 + -1) {
            }
          }
          if (bVar27) {
            iVar7 = 0;
          }
          else {
            iVar7 = iVar7 + 1;
          }
          if ((uVar16 + uVar19 < 0x74) &&
             (uVar25 = (0x20U - iVar7 < uVar23) + uVar16 + uVar19, uVar25 < 0x74)) {
            uVar23 = uVar25;
            while (uVar23 = uVar23 - 1, uVar23 != uVar19 - 1) {
              uVar8 = uVar23 - uVar19;
              if (uVar8 < uVar16) {
                uVar22 = *(uint *)((longlong)&local_784 + (ulonglong)uVar8 * 4);
              }
              else {
                uVar22 = 0;
              }
              if (uVar8 - 1 < uVar16) {
                uVar8 = *(uint *)((longlong)&local_784 + (ulonglong)(uVar8 - 1) * 4);
              }
              else {
                uVar8 = 0;
              }
              *(uint *)((longlong)&local_784 + (ulonglong)uVar23 * 4) =
                   (uVar8 & ~uVar24) >> (bVar12 & 0x1f) | (uVar22 & uVar24) << sVar3;
            }
            uVar9 = 0;
            if (uVar19 != 0) {
              do {
                *(undefined4 *)((longlong)&local_784 + uVar9 * 4) = 0;
                uVar16 = (int)uVar9 + 1;
                uVar9 = (ulonglong)uVar16;
              } while (uVar16 != uVar19);
            }
          }
          else {
            uVar25 = 0;
          }
          local_5b8 = 1;
          local_5b4[0] = 2;
          local_788 = uVar25;
          uVar16 = 1;
        }
        else {
          uVar9 = 0;
          do {
            if (local_3e4[uVar9] != *(uint *)((longlong)&local_784 + uVar9 * 4)) goto LAB_14004db93;
            uVar19 = (int)uVar9 + 1;
            uVar9 = (ulonglong)uVar19;
          } while (uVar19 != 2);
          local_7e8 = (uint *)((ulonglong)local_7e8._4_4_ << 0x20);
          uVar23 = uVar24 - 0x432 & 0x1f;
          uVar19 = uVar24 - 0x432 >> 5;
          sVar3 = (sbyte)uVar23;
          bVar12 = 0x20 - sVar3;
          uVar24 = (int)(1L << (bVar12 & 0x3f)) - 1;
          puVar1 = (uint *)((longlong)&local_784 + (ulonglong)uVar25 * 4);
          iVar7 = 0x1f;
          bVar27 = *puVar1 == 0;
          if (!bVar27) {
            for (; *puVar1 >> iVar7 == 0; iVar7 = iVar7 + -1) {
            }
          }
          if (bVar27) {
            iVar7 = 0;
          }
          else {
            iVar7 = iVar7 + 1;
          }
          if ((uVar16 + uVar19 < 0x74) &&
             (uVar25 = (0x20U - iVar7 < uVar23) + uVar16 + uVar19, uVar25 < 0x74)) {
            uVar23 = uVar25;
            while (uVar23 = uVar23 - 1, uVar23 != uVar19 - 1) {
              uVar8 = uVar23 - uVar19;
              if (uVar8 < uVar16) {
                uVar22 = *(uint *)((longlong)&local_784 + (ulonglong)uVar8 * 4);
              }
              else {
                uVar22 = 0;
              }
              if (uVar8 - 1 < uVar16) {
                uVar8 = *(uint *)((longlong)&local_784 + (ulonglong)(uVar8 - 1) * 4);
              }
              else {
                uVar8 = 0;
              }
              *(uint *)((longlong)&local_784 + (ulonglong)uVar23 * 4) =
                   (uVar8 & ~uVar24) >> (bVar12 & 0x1f) | (uVar22 & uVar24) << sVar3;
            }
            uVar9 = 0;
            if (uVar19 != 0) {
              do {
                *(undefined4 *)((longlong)&local_784 + uVar9 * 4) = 0;
                uVar16 = (int)uVar9 + 1;
                uVar9 = (ulonglong)uVar16;
              } while (uVar16 != uVar19);
            }
          }
          else {
            uVar25 = 0;
          }
          local_5b8 = 1;
          local_5b4[0] = 4;
          local_788 = uVar25;
          uVar16 = 1;
        }
      }
      if ((int)uVar6 < 0) {
        local_7e0 = -uVar6;
        uVar9 = (ulonglong)local_7e0 / 10;
        local_7f4 = (uint)uVar9;
        local_7e8 = (uint *)CONCAT44(local_7e8._4_4_,local_7f4);
        uVar19 = 0;
        if (local_7f4 != 0) {
          do {
            uVar19 = (uint)uVar9;
            if (0x26 < uVar19) {
              uVar19 = 0x26;
            }
            local_7d8 = (uint *)CONCAT44(local_7d8._4_4_,uVar19);
            uVar19 = uVar19 - 1;
            bVar12 = (&DAT_14005cd72)[(ulonglong)uVar19 * 4];
            bVar2 = (&DAT_14005cd73)[(ulonglong)uVar19 * 4];
            local_3e8 = (uint)bVar2 + (uint)bVar12;
            FUN_140028d10((undefined1 (*) [32])local_3e4,0,(ulonglong)bVar12 * 4);
            FUN_140027850((undefined8 *)(local_3e4 + bVar12),
                          (undefined8 *)
                          (&DAT_14005c460 +
                          (ulonglong)*(ushort *)(&DAT_14005cd70 + (ulonglong)uVar19 * 4) * 4),
                          (ulonglong)bVar2 << 2);
            if (local_3e8 < 2) {
              uVar9 = (ulonglong)local_3e4[0];
              if (local_3e4[0] == 0) {
LAB_14004e45f:
                uVar25 = 0;
                local_788 = uVar25;
LAB_14004e570:
                bVar27 = true;
              }
              else {
                if ((local_3e4[0] == 1) || (uVar25 == 0)) goto LAB_14004e570;
                uVar17 = 0;
                uVar15 = 0;
                do {
                  uVar14 = *(uint *)((longlong)&local_784 + uVar15 * 4) * uVar9 + uVar17;
                  *(int *)((longlong)&local_784 + uVar15 * 4) = (int)uVar14;
                  uVar17 = uVar14 >> 0x20;
                  iVar7 = (int)(uVar14 >> 0x20);
                  uVar19 = (int)uVar15 + 1;
                  uVar15 = (ulonglong)uVar19;
                } while (uVar19 != uVar25);
LAB_14004e541:
                uVar25 = local_788;
                if (iVar7 == 0) goto LAB_14004e570;
                if (local_788 < 0x73) {
                  *(int *)((longlong)&local_784 + (ulonglong)local_788 * 4) = iVar7;
                  uVar25 = local_788 + 1;
                  local_788 = uVar25;
                  goto LAB_14004e570;
                }
                uVar25 = 0;
                bVar27 = false;
                local_788 = 0;
              }
              if (!bVar27) goto LAB_14004e57b;
            }
            else {
              if (uVar25 < 2) {
                uVar19 = (uint)local_784;
                uVar9 = local_784 & 0xffffffff;
                uVar17 = (ulonglong)local_3e8 << 2;
                local_788 = local_3e8;
                if ((ulonglong)local_3e8 != 0) {
                  if (uVar17 < 0x1cd) {
                    FUN_140027850(&local_784,(undefined8 *)local_3e4,uVar17);
                  }
                  else {
                    FUN_140028d10((undefined1 (*) [32])&local_784,0,0x1cc);
                    puVar10 = __doserrno();
                    *puVar10 = 0x22;
                    FUN_14002d030();
                  }
                }
                if (uVar19 != 0) {
                  uVar25 = local_788;
                  if ((uVar19 != 1) && (local_788 != 0)) {
                    uVar17 = 0;
                    uVar15 = 0;
                    do {
                      uVar14 = *(uint *)((longlong)&local_784 + uVar15 * 4) * uVar9 + uVar17;
                      *(int *)((longlong)&local_784 + uVar15 * 4) = (int)uVar14;
                      uVar17 = uVar14 >> 0x20;
                      iVar7 = (int)(uVar14 >> 0x20);
                      uVar25 = (int)uVar15 + 1;
                      uVar15 = (ulonglong)uVar25;
                    } while (uVar25 != local_788);
                    goto LAB_14004e541;
                  }
                  goto LAB_14004e570;
                }
                goto LAB_14004e45f;
              }
              local_798 = (uint *)&local_784;
              local_7d0 = local_3e4;
              uVar19 = local_3e8;
              if (local_3e8 < uVar25) {
                uVar19 = uVar25;
                local_7d0 = (uint *)&local_784;
                uVar25 = local_3e8;
                local_798 = local_3e4;
              }
              local_788 = 0;
              uVar9 = 0;
              local_218 = 0;
              if (uVar25 != 0) {
                do {
                  uVar24 = local_798[uVar9];
                  uVar23 = (uint)uVar9;
                  if (uVar24 == 0) {
                    if (uVar23 == local_788) {
                      local_214[uVar9] = 0;
                      local_788 = uVar23 + 1;
                      local_218 = local_788;
                    }
                  }
                  else {
                    uVar17 = 0;
                    if (uVar19 != 0) {
                      do {
                        uVar8 = (uint)uVar9;
                        uVar15 = uVar9;
                        if (uVar8 == 0x73) break;
                        if (uVar8 == local_788) {
                          local_214[uVar9] = 0;
                          local_218 = uVar8 + 1;
                        }
                        uVar15 = (ulonglong)(uVar8 + 1);
                        uVar17 = (ulonglong)local_7d0[uVar8 + -uVar23] * (ulonglong)uVar24 +
                                 (ulonglong)local_214[uVar9] + uVar17;
                        local_214[uVar9] = (uint)uVar17;
                        uVar17 = uVar17 >> 0x20;
                        uVar9 = uVar15;
                        local_788 = local_218;
                      } while (-uVar23 + uVar8 + 1 != uVar19);
                      uVar24 = (uint)uVar17;
                      uVar9 = uVar15;
                      while (uVar24 != 0) {
                        uVar8 = (uint)uVar9;
                        if (uVar8 == 0x73) goto LAB_14004e57b;
                        if (uVar8 == local_788) {
                          local_214[uVar9] = 0;
                          local_218 = uVar8 + 1;
                        }
                        uVar24 = local_214[uVar9];
                        local_214[uVar9] = (uint)(uVar24 + uVar17);
                        uVar24 = (uint)(uVar24 + uVar17 >> 0x20);
                        uVar17 = (ulonglong)uVar24;
                        uVar9 = (ulonglong)(uVar8 + 1);
                        local_788 = local_218;
                      }
                    }
                    if ((int)uVar9 == 0x73) goto LAB_14004e57b;
                  }
                  uVar9 = (ulonglong)(uVar23 + 1);
                } while (uVar23 + 1 != uVar25);
              }
              uVar9 = (ulonglong)local_788 << 2;
              uVar25 = local_788;
              if ((ulonglong)local_788 != 0) {
                if (uVar9 < 0x1cd) {
                  FUN_140027850(&local_784,(undefined8 *)local_214,uVar9);
                  uVar25 = local_788;
                }
                else {
                  FUN_140028d10((undefined1 (*) [32])&local_784,0,0x1cc);
                  puVar10 = __doserrno();
                  *puVar10 = 0x22;
                  FUN_14002d030();
                  uVar25 = local_788;
                }
              }
            }
            local_7f4 = local_7f4 - (int)local_7d8;
            uVar9 = (ulonglong)local_7f4;
          } while (local_7f4 != 0);
          uVar19 = (uint)local_7e8;
        }
        iVar7 = local_7e0 + uVar19 * -10;
        if (iVar7 == 0) goto LAB_14004e0c5;
        uVar19 = *(uint *)(&DAT_14005ce08 + (ulonglong)(iVar7 - 1) * 4);
        if (uVar19 != 0) {
          if ((uVar19 != 1) && (uVar25 != 0)) {
            uVar9 = 0;
            uVar17 = 0;
            do {
              uVar15 = (ulonglong)*(uint *)((longlong)&local_784 + uVar17 * 4) * (ulonglong)uVar19 +
                       uVar9;
              *(int *)((longlong)&local_784 + uVar17 * 4) = (int)uVar15;
              uVar9 = uVar15 >> 0x20;
              uVar24 = (int)uVar17 + 1;
              uVar17 = (ulonglong)uVar24;
            } while (uVar24 != uVar25);
            iVar7 = (int)(uVar15 >> 0x20);
            uVar25 = local_788;
            if (iVar7 != 0) {
              if (0x72 < local_788) goto LAB_14004e57b;
              *(int *)((longlong)&local_784 + (ulonglong)local_788 * 4) = iVar7;
              local_788 = local_788 + 1;
              uVar25 = local_788;
            }
          }
          goto LAB_14004e0c5;
        }
LAB_14004e57b:
        local_788 = 0;
        pcVar21 = local_7a0;
      }
      else {
        uVar9 = (ulonglong)uVar6 / 10;
        local_7f0 = (uint)uVar9;
        local_7d8 = (uint *)CONCAT44(local_7d8._4_4_,local_7f0);
        iVar7 = 0;
        if (local_7f0 != 0) {
          do {
            local_7e0 = (uint)uVar9;
            if (0x26 < local_7e0) {
              local_7e0 = 0x26;
            }
            uVar19 = local_7e0 - 1;
            bVar12 = (&DAT_14005cd72)[(ulonglong)uVar19 * 4];
            bVar2 = (&DAT_14005cd73)[(ulonglong)uVar19 * 4];
            local_3e8 = (uint)bVar2 + (uint)bVar12;
            FUN_140028d10((undefined1 (*) [32])local_3e4,0,(ulonglong)bVar12 * 4);
            FUN_140027850((undefined8 *)(local_3e4 + bVar12),
                          (undefined8 *)
                          (&DAT_14005c460 +
                          (ulonglong)*(ushort *)(&DAT_14005cd70 + (ulonglong)uVar19 * 4) * 4),
                          (ulonglong)bVar2 << 2);
            uVar19 = local_5b4[0];
            if (local_3e8 < 2) {
              uVar9 = (ulonglong)local_3e4[0];
              if (local_3e4[0] == 0) {
LAB_14004df72:
                local_5b8 = 0;
LAB_14004e092:
                uVar16 = local_5b8;
LAB_14004e0b0:
                bVar27 = true;
              }
              else {
                if ((local_3e4[0] == 1) || (uVar16 == 0)) goto LAB_14004e0b0;
                uVar17 = 0;
                uVar15 = 0;
                do {
                  uVar14 = local_5b4[uVar15] * uVar9 + uVar17;
                  local_5b4[uVar15] = (uint)uVar14;
                  uVar17 = uVar14 >> 0x20;
                  uVar19 = (uint)(uVar14 >> 0x20);
                  uVar24 = (int)uVar15 + 1;
                  uVar15 = (ulonglong)uVar24;
                } while (uVar24 != uVar16);
LAB_14004e06c:
                uVar16 = local_5b8;
                if (uVar19 == 0) goto LAB_14004e0b0;
                if (local_5b8 < 0x73) {
                  local_5b4[local_5b8] = uVar19;
                  local_5b8 = local_5b8 + 1;
                  goto LAB_14004e092;
                }
                uVar16 = 0;
                bVar27 = false;
                local_5b8 = 0;
              }
              if (!bVar27) goto LAB_14004e0bb;
            }
            else {
              if (uVar16 < 2) {
                uVar9 = (ulonglong)local_5b4[0];
                uVar17 = (ulonglong)local_3e8 << 2;
                local_5b8 = local_3e8;
                if ((ulonglong)local_3e8 != 0) {
                  if (uVar17 < 0x1cd) {
                    FUN_140027850((undefined8 *)local_5b4,(undefined8 *)local_3e4,uVar17);
                  }
                  else {
                    FUN_140028d10((undefined1 (*) [32])local_5b4,0,0x1cc);
                    puVar10 = __doserrno();
                    *puVar10 = 0x22;
                    FUN_14002d030();
                  }
                }
                if (uVar19 != 0) {
                  uVar16 = local_5b8;
                  if ((uVar19 != 1) && (local_5b8 != 0)) {
                    uVar17 = 0;
                    uVar15 = 0;
                    do {
                      uVar14 = local_5b4[uVar15] * uVar9 + uVar17;
                      local_5b4[uVar15] = (uint)uVar14;
                      uVar17 = uVar14 >> 0x20;
                      uVar19 = (uint)(uVar14 >> 0x20);
                      uVar16 = (int)uVar15 + 1;
                      uVar15 = (ulonglong)uVar16;
                    } while (uVar16 != local_5b8);
                    goto LAB_14004e06c;
                  }
                  goto LAB_14004e0b0;
                }
                goto LAB_14004df72;
              }
              local_7d0 = local_5b4;
              local_7e8 = local_3e4;
              uVar19 = local_3e8;
              if (local_3e8 < uVar16) {
                uVar19 = uVar16;
                local_7e8 = local_5b4;
                local_7d0 = local_3e4;
                uVar16 = local_3e8;
              }
              uVar17 = 0;
              uVar9 = 0;
              local_218 = 0;
              if (uVar16 != 0) {
                do {
                  uVar24 = local_7d0[uVar9];
                  iVar7 = (int)uVar9;
                  if (uVar24 == 0) {
                    if (iVar7 == (int)uVar17) {
                      local_214[uVar9] = 0;
                      uVar17 = (ulonglong)(iVar7 + 1U);
                      local_218 = iVar7 + 1U;
                    }
                  }
                  else {
                    uVar15 = 0;
                    if (uVar19 != 0) {
                      do {
                        iVar20 = (int)uVar9;
                        uVar14 = uVar9;
                        if (iVar20 == 0x73) break;
                        if (iVar20 == (int)uVar17) {
                          local_214[uVar9] = 0;
                          local_218 = iVar20 + 1;
                        }
                        uVar14 = (ulonglong)(iVar20 + 1U);
                        uVar15 = (ulonglong)local_7e8[(uint)(iVar20 + -iVar7)] * (ulonglong)uVar24 +
                                 uVar15 + (ulonglong)local_214[uVar9];
                        local_214[uVar9] = (uint)uVar15;
                        uVar17 = (ulonglong)local_218;
                        uVar15 = uVar15 >> 0x20;
                        uVar9 = uVar14;
                      } while (iVar20 + 1U + -iVar7 != uVar19);
                      uVar24 = (uint)uVar15;
                      uVar9 = uVar14;
                      while (uVar24 != 0) {
                        iVar20 = (int)uVar9;
                        if (iVar20 == 0x73) goto LAB_14004e0bb;
                        if (iVar20 == (int)uVar17) {
                          local_214[uVar9] = 0;
                          local_218 = iVar20 + 1U;
                        }
                        uVar24 = local_214[uVar9];
                        local_214[uVar9] = (uint)(uVar15 + uVar24);
                        uVar17 = (ulonglong)local_218;
                        uVar24 = (uint)(uVar15 + uVar24 >> 0x20);
                        uVar15 = (ulonglong)uVar24;
                        uVar9 = (ulonglong)(iVar20 + 1U);
                      }
                    }
                    if ((int)uVar9 == 0x73) goto LAB_14004e0bb;
                  }
                  uVar9 = (ulonglong)(iVar7 + 1U);
                } while (iVar7 + 1U != uVar16);
              }
              local_5b8 = (uint)uVar17;
              uVar16 = 0;
              if (uVar17 != 0) {
                if (uVar17 << 2 < 0x1cd) {
                  FUN_140027850((undefined8 *)local_5b4,(undefined8 *)local_214,uVar17 << 2);
                  uVar16 = local_5b8;
                }
                else {
                  FUN_140028d10((undefined1 (*) [32])local_5b4,0,0x1cc);
                  puVar10 = __doserrno();
                  *puVar10 = 0x22;
                  FUN_14002d030();
                  uVar16 = local_5b8;
                }
              }
            }
            local_7f0 = local_7f0 - local_7e0;
            uVar9 = (ulonglong)local_7f0;
          } while (local_7f0 != 0);
          iVar7 = (int)local_7d8;
        }
        iVar7 = uVar6 + iVar7 * -10;
        if (iVar7 != 0) {
          uVar19 = *(uint *)(&DAT_14005ce08 + (ulonglong)(iVar7 - 1) * 4);
          if (uVar19 == 0) {
LAB_14004e0bb:
            local_5b8 = 0;
LAB_14004e0be:
            uVar16 = local_5b8;
          }
          else if ((uVar19 != 1) && (uVar16 != 0)) {
            uVar9 = 0;
            uVar17 = 0;
            do {
              uVar15 = (ulonglong)local_5b4[uVar17] * (ulonglong)uVar19 + uVar9;
              local_5b4[uVar17] = (uint)uVar15;
              uVar9 = uVar15 >> 0x20;
              uVar24 = (int)uVar17 + 1;
              uVar17 = (ulonglong)uVar24;
            } while (uVar24 != uVar16);
            uVar19 = (uint)(uVar15 >> 0x20);
            uVar16 = local_5b8;
            if (uVar19 != 0) {
              if (0x72 < local_5b8) goto LAB_14004e0bb;
              local_5b4[local_5b8] = uVar19;
              local_5b8 = local_5b8 + 1;
              goto LAB_14004e0be;
            }
          }
        }
LAB_14004e0c5:
        pcVar21 = local_7a0;
        if (uVar25 != 0) {
          uVar9 = 0;
          uVar17 = 0;
          do {
            uVar15 = uVar9 + (ulonglong)*(uint *)((longlong)&local_784 + uVar17 * 4) * 10;
            *(int *)((longlong)&local_784 + uVar17 * 4) = (int)uVar15;
            uVar19 = (int)uVar17 + 1;
            uVar17 = (ulonglong)uVar19;
            uVar9 = uVar15 >> 0x20;
          } while (uVar19 != uVar25);
          iVar7 = (int)(uVar15 >> 0x20);
          if (iVar7 != 0) {
            if (local_788 < 0x73) {
              *(int *)((longlong)&local_784 + (ulonglong)local_788 * 4) = iVar7;
              local_788 = local_788 + 1;
            }
            else {
              local_3e8 = 0;
              local_788 = 0;
              memcpy_s(&local_784,0x1cc,local_3e4,0);
            }
          }
        }
      }
      uVar9 = FUN_140033260(&local_788,&local_5b8);
      if ((int)uVar9 == 10) {
        uVar6 = uVar6 + 1;
        *pcVar21 = '1';
        pcVar18 = pcVar21 + 1;
        if (uVar16 != 0) {
          uVar9 = 0;
          uVar17 = 0;
          do {
            uVar15 = uVar9 + (ulonglong)local_5b4[uVar17] * 10;
            local_5b4[uVar17] = (uint)uVar15;
            uVar25 = (int)uVar17 + 1;
            uVar17 = (ulonglong)uVar25;
            uVar9 = uVar15 >> 0x20;
          } while (uVar25 != uVar16);
          uVar25 = (uint)(uVar15 >> 0x20);
          if (uVar25 != 0) {
            if (local_5b8 < 0x73) {
              local_5b4[local_5b8] = uVar25;
              local_5b8 = local_5b8 + 1;
            }
            else {
              local_3e8 = 0;
              local_5b8 = 0;
              memcpy_s(local_5b4,0x1cc,local_3e4,0);
            }
          }
        }
      }
      else if ((int)uVar9 == 0) {
        uVar6 = uVar6 - 1;
        pcVar18 = pcVar21;
      }
      else {
        pcVar18 = pcVar21 + 1;
        *pcVar21 = (char)uVar9 + '0';
      }
      local_790[1] = uVar6;
      uVar25 = local_7c8;
      if (((-1 < (int)uVar6) && (local_7c8 < 0x80000000)) && (local_7c4 == 0)) {
        uVar25 = local_7c8 + uVar6;
      }
      uVar9 = (ulonglong)uVar25;
      if (param_6 - 1 < (ulonglong)uVar25) {
        uVar9 = param_6 - 1;
      }
      pcVar21 = pcVar21 + uVar9;
      bVar27 = false;
      while ((pcVar18 != pcVar21 && (local_788 != 0))) {
        uVar9 = 0;
        uVar17 = 0;
        do {
          uVar15 = (ulonglong)*(uint *)((longlong)&local_784 + uVar17 * 4) * 1000000000 + uVar9;
          *(int *)((longlong)&local_784 + uVar17 * 4) = (int)uVar15;
          uVar9 = uVar15 >> 0x20;
          uVar25 = (int)uVar17 + 1;
          uVar17 = (ulonglong)uVar25;
        } while (uVar25 != local_788);
        iVar7 = (int)(uVar15 >> 0x20);
        if (iVar7 != 0) {
          if (local_788 < 0x73) {
            *(int *)((longlong)&local_784 + (ulonglong)local_788 * 4) = iVar7;
            local_788 = local_788 + 1;
          }
          else {
            local_3e8 = 0;
            local_788 = 0;
            memcpy_s(&local_784,0x1cc,local_3e4,0);
          }
        }
        uVar9 = FUN_140033260(&local_788,&local_5b8);
        uVar25 = 8;
        do {
          uVar17 = (uVar9 & 0xffffffff) / 10;
          cVar13 = (char)uVar9 + (char)uVar17 * -10 + '0';
          if (uVar25 < (uint)((int)pcVar21 - (int)pcVar18)) {
            pcVar18[uVar25] = cVar13;
          }
          else if (cVar13 != '0') {
            bVar27 = true;
          }
          uVar25 = uVar25 - 1;
          uVar9 = uVar17;
        } while (uVar25 != 0xffffffff);
        lVar11 = (longlong)pcVar21 - (longlong)pcVar18;
        if (9 < lVar11) {
          lVar11 = 9;
        }
        pcVar18 = pcVar18 + lVar11;
      }
      *pcVar18 = '\0';
      if ((local_788 != 0) || (bVar27)) {
        uVar26 = 0;
      }
      _controlfp_s(&local_7c4,local_7c0,local_7bc);
      goto LAB_14004ea2f;
    }
    param_4[1] = 0;
    pcVar21 = "0";
  }
  else {
    if (uVar9 != 0x7ff) goto LAB_14004d982;
    if (((ulonglong)puVar1 & 0xfffffffffffff) == 0) {
      uVar25 = 1;
    }
    else if (((longlong)puVar1 < 0) && (((ulonglong)puVar1 & 0xfffffffffffff) == 0x8000000000000)) {
      uVar25 = 4;
    }
    else {
      uVar25 = ~(uint)((ulonglong)puVar1 >> 0x33) & 1 | 2;
    }
    param_4[1] = 1;
    if (uVar25 == 1) {
      eVar5 = strcpy_s(param_5,param_6,"1#INF");
      if (eVar5 != 0) goto LAB_14004ea64;
      uVar26 = 0;
      goto LAB_14004ea2f;
    }
    if (uVar25 == 2) {
      pcVar21 = "1#QNAN";
    }
    else if (uVar25 == 3) {
      pcVar21 = "1#SNAN";
    }
    else {
      if (uVar25 != 4) goto LAB_14004d982;
      pcVar21 = "1#IND";
    }
  }
  eVar5 = strcpy_s(param_5,param_6,pcVar21);
  if (eVar5 != 0) {
LAB_14004ea64:
                    /* WARNING: Subroutine does not return */
    _invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
  }
LAB_14004ea2f:
  if (local_7b0 != '\0') {
    FUN_140050c3c(local_7b8);
  }
  return uVar26;
}

