// FUN_14003132c @ 14003132c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined8 FUN_14003132c(uint *param_1,undefined8 *param_2)

{
  byte bVar1;
  sbyte sVar2;
  uint uVar3;
  uint uVar4;
  uint uVar5;
  uint uVar6;
  uint uVar7;
  uint uVar8;
  int iVar9;
  uint uVar10;
  uint *puVar11;
  ulong *puVar12;
  ulonglong *puVar13;
  undefined8 uVar14;
  byte bVar15;
  uint uVar16;
  uint uVar17;
  uint uVar18;
  ulonglong uVar19;
  ulonglong uVar20;
  longlong lVar21;
  uint uVar22;
  uint *puVar23;
  uint uVar24;
  uint *puVar25;
  ulonglong uVar26;
  uint uVar27;
  uint uVar28;
  rsize_t _MaxCount;
  uint uVar29;
  uint *puVar30;
  ulonglong uVar31;
  int iVar32;
  ulonglong uVar33;
  ulonglong uVar34;
  bool bVar35;
  undefined1 auStackY_bb8 [32];
  uint local_b88;
  undefined1 local_b24 [460];
  uint local_958;
  uint local_954 [115];
  uint local_788;
  uint local_784 [115];
  uint local_5b8;
  undefined8 local_5b4;
  uint local_3e8;
  uint local_3e4 [115];
  uint local_218;
  uint local_214 [115];
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStackY_bb8;
  uVar4 = param_1[1];
  uVar3 = (-(uint)(*(char *)(param_2 + 1) != '\0') & 0x1d) + 0x19;
  uVar26 = 0;
  uVar16 = 0;
  local_788 = 0;
  uVar29 = *param_1;
  if ((int)*param_1 < 0) {
    uVar29 = uVar16;
  }
  uVar27 = uVar29;
  if (uVar4 <= uVar29) {
    uVar27 = uVar4;
  }
  uVar29 = uVar29 - uVar27;
  puVar25 = (uint *)((longlong)param_1 + (ulonglong)uVar27 + 8);
  puVar11 = (uint *)((longlong)param_1 + (ulonglong)uVar4 + 8);
  puVar30 = param_1 + 2;
  uVar4 = (int)puVar11 - (int)puVar25;
  uVar31 = uVar26;
  uVar20 = uVar26;
  uVar34 = uVar26;
  if (puVar30 != puVar25) {
    do {
      uVar28 = (uint)uVar34;
      iVar32 = (int)uVar31;
      uVar27 = uVar28;
      if (iVar32 == 9) {
        iVar32 = 0;
        uVar31 = uVar26;
        uVar33 = uVar26;
        if ((uint)uVar20 != 0) {
          do {
            uVar27 = (int)uVar33 + 1;
            uVar19 = (ulonglong)local_784[uVar33] * 1000000000 + uVar31;
            local_784[uVar33] = (uint)uVar19;
            uVar31 = uVar19 >> 0x20;
            uVar33 = (ulonglong)uVar27;
          } while (uVar27 != (uint)uVar20);
          uVar27 = (uint)(uVar19 >> 0x20);
          if (uVar27 == 0) {
            uVar20 = (ulonglong)local_788;
          }
          else if (local_788 < 0x73) {
            local_784[local_788] = uVar27;
            local_788 = local_788 + 1;
            uVar20 = (ulonglong)local_788;
          }
          else {
            local_788 = 0;
            uVar20 = uVar26;
          }
        }
        uVar27 = uVar16;
        if (uVar28 != 0) {
          uVar31 = uVar26;
          uVar22 = 0;
          if ((int)uVar20 != 0) {
            do {
              uVar22 = (int)uVar31 + 1;
              uVar33 = uVar34 + local_784[uVar31];
              local_784[uVar31] = (uint)uVar33;
              uVar20 = (ulonglong)local_788;
              uVar34 = uVar33 >> 0x20;
              uVar28 = (uint)(uVar33 >> 0x20);
              uVar31 = (ulonglong)uVar22;
            } while (uVar22 != local_788);
            uVar22 = local_788;
            if (uVar28 == 0) goto LAB_1400314e1;
          }
          if (uVar22 < 0x73) {
            local_784[uVar22] = uVar28;
            uVar20 = (ulonglong)(local_788 + 1);
            local_788 = local_788 + 1;
          }
          else {
            uVar20 = 0;
            local_788 = 0;
          }
        }
      }
LAB_1400314e1:
      uVar28 = *puVar30;
      uVar22 = iVar32 + 1;
      uVar31 = (ulonglong)uVar22;
      puVar30 = (uint *)((longlong)puVar30 + 1);
      uVar27 = (uint)(byte)uVar28 + uVar27 * 10;
      uVar34 = (ulonglong)uVar27;
    } while (puVar30 != puVar25);
    if (uVar22 != 0) {
      uVar31 = uVar31 / 10;
      uVar28 = (uint)uVar31;
      uVar16 = uVar28;
      while (uVar7 = (uint)uVar20, uVar16 != 0) {
        uVar10 = (uint)uVar31;
        if (0x26 < (uint)uVar31) {
          uVar10 = 0x26;
        }
        uVar5 = uVar10 - 1;
        bVar15 = (&DAT_14005cd72)[(ulonglong)uVar5 * 4];
        bVar1 = (&DAT_14005cd73)[(ulonglong)uVar5 * 4];
        local_3e8 = (uint)bVar1 + (uint)bVar15;
        FUN_140028d10((undefined1 (*) [32])local_3e4,0,(ulonglong)bVar15 * 4);
        FUN_140027850((undefined8 *)(local_3e4 + bVar15),
                      (undefined8 *)
                      (&DAT_14005c460 +
                      (ulonglong)*(ushort *)(&DAT_14005cd70 + (ulonglong)uVar5 * 4) * 4),
                      (ulonglong)bVar1 << 2);
        uVar5 = local_784[0];
        if (local_3e8 < 2) {
          uVar26 = (ulonglong)local_3e4[0];
          uVar31 = 0;
          if (local_3e4[0] == 0) {
LAB_1400315ab:
            uVar20 = 0;
            local_788 = 0;
LAB_1400316fc:
            bVar35 = true;
          }
          else {
            if ((local_3e4[0] == 1) || (uVar33 = uVar31, uVar7 == 0)) goto LAB_1400316fc;
            do {
              uVar8 = (int)uVar33 + 1;
              uVar20 = local_784[uVar33] * uVar26 + uVar31;
              local_784[uVar33] = (uint)uVar20;
              uVar31 = uVar20 >> 0x20;
              uVar5 = (uint)(uVar20 >> 0x20);
              uVar33 = (ulonglong)uVar8;
            } while (uVar8 != uVar7);
LAB_1400316b7:
            if (uVar5 == 0) {
              uVar20 = (ulonglong)local_788;
              goto LAB_1400316fc;
            }
            if (local_788 < 0x73) {
              local_784[local_788] = uVar5;
              uVar20 = (ulonglong)(local_788 + 1);
              local_788 = local_788 + 1;
              goto LAB_1400316fc;
            }
            bVar35 = false;
            local_788 = 0;
            uVar20 = 0;
          }
          if (!bVar35) goto LAB_140031999;
        }
        else {
          if (uVar7 < 2) {
            uVar26 = (ulonglong)local_784[0];
            uVar31 = (ulonglong)local_3e8 << 2;
            local_788 = local_3e8;
            uVar20 = 0;
            if ((ulonglong)local_3e8 != 0) {
              if (uVar31 < 0x1cd) {
                FUN_140027850((undefined8 *)local_784,(undefined8 *)local_3e4,uVar31);
              }
              else {
                FUN_140028d10((undefined1 (*) [32])local_784,0,0x1cc);
                puVar12 = __doserrno();
                *puVar12 = 0x22;
                FUN_14002d030();
              }
              uVar20 = (ulonglong)local_788;
            }
            uVar31 = 0;
            if (uVar5 != 0) {
              if ((uVar5 != 1) && (uVar33 = uVar31, (uint)uVar20 != 0)) {
                do {
                  uVar7 = (int)uVar33 + 1;
                  uVar19 = local_784[uVar33] * uVar26 + uVar31;
                  local_784[uVar33] = (uint)uVar19;
                  uVar31 = uVar19 >> 0x20;
                  uVar5 = (uint)(uVar19 >> 0x20);
                  uVar33 = (ulonglong)uVar7;
                } while (uVar7 != (uint)uVar20);
                goto LAB_1400316b7;
              }
              goto LAB_1400316fc;
            }
            goto LAB_1400315ab;
          }
          puVar30 = local_784;
          puVar23 = local_3e4;
          uVar5 = uVar7;
          if (local_3e8 < uVar7) {
            puVar23 = local_784;
            uVar5 = local_3e8;
            puVar30 = local_3e4;
          }
          uVar26 = 0;
          local_5b8 = 0;
          uVar8 = local_3e8;
          if (local_3e8 < uVar7) {
            uVar8 = uVar7;
          }
          uVar31 = uVar26;
          if (uVar5 != 0) {
            do {
              uVar20 = 0;
              uVar18 = (uint)uVar26;
              uVar7 = puVar30[uVar26];
              if (uVar7 == 0) {
                if (uVar18 == (uint)uVar31) {
                  uVar31 = (ulonglong)(uVar18 + 1);
                  *(undefined4 *)((longlong)&local_5b4 + uVar26 * 4) = 0;
                  local_5b8 = uVar18 + 1;
                }
              }
              else {
                uVar6 = uVar18;
                if (uVar8 != 0) {
                  do {
                    iVar32 = (int)uVar26;
                    uVar33 = uVar26;
                    if (iVar32 == 0x73) break;
                    if (iVar32 == (int)uVar31) {
                      *(undefined4 *)((longlong)&local_5b4 + uVar26 * 4) = 0;
                      local_5b8 = iVar32 + 1;
                    }
                    uVar33 = (ulonglong)(iVar32 + 1U);
                    uVar20 = (ulonglong)puVar23[iVar32 + -uVar18] * (ulonglong)uVar7 + uVar20 +
                             (ulonglong)*(uint *)((longlong)&local_5b4 + uVar26 * 4);
                    *(int *)((longlong)&local_5b4 + uVar26 * 4) = (int)uVar20;
                    uVar31 = (ulonglong)local_5b8;
                    uVar20 = uVar20 >> 0x20;
                    uVar26 = uVar33;
                  } while (-uVar18 + iVar32 + 1U != uVar8);
                  uVar6 = (uint)uVar33;
                  uVar7 = (uint)uVar20;
                  while (uVar7 != 0) {
                    iVar32 = (int)uVar33;
                    if (iVar32 == 0x73) goto LAB_140031999;
                    uVar6 = iVar32 + 1;
                    if (iVar32 == (int)uVar31) {
                      *(undefined4 *)((longlong)&local_5b4 + uVar33 * 4) = 0;
                      local_5b8 = uVar6;
                    }
                    lVar21 = *(uint *)((longlong)&local_5b4 + uVar33 * 4) + uVar20;
                    *(int *)((longlong)&local_5b4 + uVar33 * 4) = (int)lVar21;
                    uVar31 = (ulonglong)local_5b8;
                    uVar7 = (uint)((ulonglong)lVar21 >> 0x20);
                    uVar20 = (ulonglong)uVar7;
                    uVar33 = (ulonglong)uVar6;
                  }
                }
                if (uVar6 == 0x73) goto LAB_140031999;
              }
              uVar26 = (ulonglong)(uVar18 + 1);
            } while (uVar18 + 1 != uVar5);
          }
          local_788 = (uint)uVar31;
          uVar20 = 0;
          if (uVar31 != 0) {
            if (uVar31 << 2 < 0x1cd) {
              FUN_140027850((undefined8 *)local_784,&local_5b4,uVar31 << 2);
            }
            else {
              FUN_140028d10((undefined1 (*) [32])local_784,0,0x1cc);
              puVar12 = __doserrno();
              *puVar12 = 0x22;
              FUN_14002d030();
            }
            uVar20 = (ulonglong)local_788;
          }
        }
        uVar16 = uVar16 - uVar10;
        uVar31 = (ulonglong)uVar16;
      }
      uVar26 = 0;
      iVar32 = uVar22 + uVar28 * -10;
      if (iVar32 != 0) {
        uVar16 = *(uint *)(&DAT_14005ce08 + (ulonglong)(iVar32 - 1) * 4);
        if (uVar16 == 0) {
LAB_140031999:
          uVar20 = 0;
          local_788 = 0;
        }
        else if ((uVar16 != 1) && (uVar7 != 0)) {
          uVar31 = uVar26;
          do {
            uVar28 = (int)uVar31 + 1;
            uVar20 = (ulonglong)local_784[uVar31] * (ulonglong)uVar16 + uVar26;
            local_784[uVar31] = (uint)uVar20;
            uVar26 = uVar20 >> 0x20;
            uVar31 = (ulonglong)uVar28;
          } while (uVar28 != uVar7);
          uVar16 = (uint)(uVar20 >> 0x20);
          if (uVar16 == 0) {
            uVar20 = (ulonglong)local_788;
          }
          else {
            if (0x72 < local_788) goto LAB_140031999;
            local_784[local_788] = uVar16;
            uVar20 = (ulonglong)(local_788 + 1);
            local_788 = local_788 + 1;
          }
        }
      }
      if (uVar27 != 0) {
        uVar26 = 0;
        uVar16 = 0;
        if ((int)uVar20 != 0) {
          do {
            uVar28 = (int)uVar26 + 1;
            uVar16 = local_784[uVar26];
            local_784[uVar26] = (uint)(uVar16 + uVar34);
            uVar20 = (ulonglong)local_788;
            uVar27 = (uint)(uVar16 + uVar34 >> 0x20);
            uVar34 = (ulonglong)uVar27;
            uVar26 = (ulonglong)uVar28;
          } while (uVar28 != local_788);
          uVar16 = local_788;
          if (uVar27 == 0) goto LAB_140031a1d;
        }
        if (uVar16 < 0x73) {
          local_784[uVar16] = uVar27;
          uVar20 = (ulonglong)(local_788 + 1);
          local_788 = local_788 + 1;
        }
        else {
          uVar20 = 0;
          local_788 = 0;
        }
      }
    }
  }
LAB_140031a1d:
  uVar16 = (uint)uVar20;
  uVar26 = (ulonglong)uVar29;
  if (uVar29 == 0) {
LAB_140031f37:
    if (uVar16 == 0) goto LAB_140031f3c;
    iVar9 = 0;
    iVar32 = 0x1f;
    bVar35 = local_784[uVar16 - 1] != 0;
    if (bVar35) {
      for (; local_784[uVar16 - 1] >> iVar32 == 0; iVar32 = iVar32 + -1) {
      }
    }
    if (bVar35) {
      iVar9 = iVar32 + 1;
    }
    uVar29 = (uVar16 - 1) * 0x20 + iVar9;
  }
  else {
    uVar26 = (ulonglong)uVar29 / 10;
    uVar28 = (uint)uVar26;
    uVar27 = uVar28;
    while (uVar27 != 0) {
      uVar16 = (uint)uVar20;
      uVar22 = (uint)uVar26;
      if (0x26 < (uint)uVar26) {
        uVar22 = 0x26;
      }
      uVar7 = uVar22 - 1;
      bVar15 = (&DAT_14005cd72)[(ulonglong)uVar7 * 4];
      bVar1 = (&DAT_14005cd73)[(ulonglong)uVar7 * 4];
      local_3e8 = (uint)bVar1 + (uint)bVar15;
      FUN_140028d10((undefined1 (*) [32])local_3e4,0,(ulonglong)bVar15 * 4);
      FUN_140027850((undefined8 *)(local_3e4 + bVar15),
                    (undefined8 *)
                    (&DAT_14005c460 +
                    (ulonglong)*(ushort *)(&DAT_14005cd70 + (ulonglong)uVar7 * 4) * 4),
                    (ulonglong)bVar1 << 2);
      uVar7 = local_784[0];
      if (local_3e8 < 2) {
        uVar26 = (ulonglong)local_3e4[0];
        uVar31 = 0;
        if (local_3e4[0] == 0) {
LAB_140031ad1:
          uVar20 = 0;
          local_788 = 0;
LAB_140031c22:
          bVar35 = true;
        }
        else {
          if ((local_3e4[0] == 1) || (uVar34 = uVar31, uVar16 == 0)) goto LAB_140031c22;
          do {
            uVar10 = (int)uVar34 + 1;
            uVar20 = local_784[uVar34] * uVar26 + uVar31;
            local_784[uVar34] = (uint)uVar20;
            uVar31 = uVar20 >> 0x20;
            uVar7 = (uint)(uVar20 >> 0x20);
            uVar34 = (ulonglong)uVar10;
          } while (uVar10 != uVar16);
LAB_140031bdd:
          if (uVar7 == 0) {
            uVar20 = (ulonglong)local_788;
            goto LAB_140031c22;
          }
          if (local_788 < 0x73) {
            local_784[local_788] = uVar7;
            uVar20 = (ulonglong)(local_788 + 1);
            local_788 = local_788 + 1;
            goto LAB_140031c22;
          }
          bVar35 = false;
          local_788 = 0;
          uVar20 = 0;
        }
        if (!bVar35) goto LAB_140031c2c;
      }
      else {
        if (uVar16 < 2) {
          uVar26 = (ulonglong)local_784[0];
          uVar31 = (ulonglong)local_3e8 << 2;
          local_788 = local_3e8;
          uVar20 = 0;
          if ((ulonglong)local_3e8 != 0) {
            if (uVar31 < 0x1cd) {
              FUN_140027850((undefined8 *)local_784,(undefined8 *)local_3e4,uVar31);
            }
            else {
              FUN_140028d10((undefined1 (*) [32])local_784,0,0x1cc);
              puVar12 = __doserrno();
              *puVar12 = 0x22;
              FUN_14002d030();
            }
            uVar20 = (ulonglong)local_788;
          }
          uVar31 = 0;
          if (uVar7 != 0) {
            if ((uVar7 != 1) && (uVar34 = uVar31, (uint)uVar20 != 0)) {
              do {
                uVar16 = (int)uVar34 + 1;
                uVar33 = local_784[uVar34] * uVar26 + uVar31;
                local_784[uVar34] = (uint)uVar33;
                uVar31 = uVar33 >> 0x20;
                uVar7 = (uint)(uVar33 >> 0x20);
                uVar34 = (ulonglong)uVar16;
              } while (uVar16 != (uint)uVar20);
              goto LAB_140031bdd;
            }
            goto LAB_140031c22;
          }
          goto LAB_140031ad1;
        }
        puVar30 = local_784;
        puVar23 = local_3e4;
        uVar7 = uVar16;
        if (local_3e8 < uVar16) {
          puVar23 = local_784;
          uVar7 = local_3e8;
          puVar30 = local_3e4;
        }
        uVar26 = 0;
        local_5b8 = 0;
        uVar10 = local_3e8;
        if (local_3e8 < uVar16) {
          uVar10 = uVar16;
        }
        uVar31 = uVar26;
        if (uVar7 != 0) {
          do {
            uVar20 = 0;
            uVar5 = (uint)uVar26;
            uVar16 = puVar30[uVar26];
            if (uVar16 == 0) {
              if (uVar5 == (uint)uVar31) {
                uVar31 = (ulonglong)(uVar5 + 1);
                *(undefined4 *)((longlong)&local_5b4 + uVar26 * 4) = 0;
                local_5b8 = uVar5 + 1;
              }
            }
            else {
              uVar8 = uVar5;
              if (uVar10 != 0) {
                do {
                  iVar32 = (int)uVar26;
                  uVar34 = uVar26;
                  if (iVar32 == 0x73) break;
                  if (iVar32 == (int)uVar31) {
                    *(undefined4 *)((longlong)&local_5b4 + uVar26 * 4) = 0;
                    local_5b8 = iVar32 + 1;
                  }
                  uVar34 = (ulonglong)(iVar32 + 1U);
                  uVar20 = (ulonglong)puVar23[iVar32 + -uVar5] * (ulonglong)uVar16 + uVar20 +
                           (ulonglong)*(uint *)((longlong)&local_5b4 + uVar26 * 4);
                  *(int *)((longlong)&local_5b4 + uVar26 * 4) = (int)uVar20;
                  uVar31 = (ulonglong)local_5b8;
                  uVar20 = uVar20 >> 0x20;
                  uVar26 = uVar34;
                } while (-uVar5 + iVar32 + 1U != uVar10);
                uVar8 = (uint)uVar34;
                uVar16 = (uint)uVar20;
                while (uVar16 != 0) {
                  iVar32 = (int)uVar34;
                  if (iVar32 == 0x73) goto LAB_140031c2c;
                  uVar8 = iVar32 + 1;
                  if (iVar32 == (int)uVar31) {
                    *(undefined4 *)((longlong)&local_5b4 + uVar34 * 4) = 0;
                    local_5b8 = uVar8;
                  }
                  lVar21 = uVar20 + *(uint *)((longlong)&local_5b4 + uVar34 * 4);
                  *(int *)((longlong)&local_5b4 + uVar34 * 4) = (int)lVar21;
                  uVar31 = (ulonglong)local_5b8;
                  uVar16 = (uint)((ulonglong)lVar21 >> 0x20);
                  uVar20 = (ulonglong)uVar16;
                  uVar34 = (ulonglong)uVar8;
                }
              }
              if (uVar8 == 0x73) goto LAB_140031c2c;
            }
            uVar26 = (ulonglong)(uVar5 + 1);
          } while (uVar5 + 1 != uVar7);
        }
        local_788 = (uint)uVar31;
        uVar20 = 0;
        if (uVar31 != 0) {
          if (uVar31 << 2 < 0x1cd) {
            FUN_140027850((undefined8 *)local_784,&local_5b4,uVar31 << 2);
          }
          else {
            FUN_140028d10((undefined1 (*) [32])local_784,0,0x1cc);
            puVar12 = __doserrno();
            *puVar12 = 0x22;
            FUN_14002d030();
          }
          uVar20 = (ulonglong)local_788;
        }
      }
      uVar16 = (uint)uVar20;
      uVar27 = uVar27 - uVar22;
      uVar26 = (ulonglong)uVar27;
    }
    uVar31 = 0;
    uVar29 = uVar29 + uVar28 * -10;
    uVar26 = (ulonglong)uVar29;
    if (uVar29 == 0) goto LAB_140031f37;
    uVar29 = *(uint *)(&DAT_14005ce08 + (ulonglong)(uVar29 - 1) * 4);
    if (uVar29 == 0) {
      local_788 = 0;
      uVar16 = 0;
      goto LAB_140031f37;
    }
    if (uVar29 == 1) goto LAB_140031f37;
    uVar20 = uVar31;
    if (uVar16 != 0) {
      do {
        uVar27 = (int)uVar20 + 1;
        uVar26 = (ulonglong)local_784[uVar20] * (ulonglong)uVar29 + uVar31;
        local_784[uVar20] = (uint)uVar26;
        uVar31 = uVar26 >> 0x20;
        uVar20 = (ulonglong)uVar27;
      } while (uVar27 != uVar16);
      uVar29 = (uint)(uVar26 >> 0x20);
      uVar26 = uVar31;
      uVar16 = local_788;
      if (uVar29 != 0) {
        if (0x72 < local_788) {
LAB_140031c2c:
          puVar13 = (ulonglong *)*param_2;
          if (*(char *)(param_2 + 1) == '\0') {
            *(uint *)puVar13 =
                 (-(uint)((char)param_1[0xc2] != '\0') & 0x80000000) + 0x7f800000 |
                 (uint)*puVar13 & 0x7f800000;
          }
          else {
            *puVar13 = (-(ulonglong)((char)param_1[0xc2] != '\0') & 0x8000000000000000) +
                       0x7ff0000000000000 | *puVar13 & 0x7ff0000000000000;
          }
          return 3;
        }
        local_784[local_788] = uVar29;
        local_788 = local_788 + 1;
        uVar16 = local_788;
      }
      goto LAB_140031f37;
    }
LAB_140031f3c:
    uVar29 = 0;
  }
  uVar31 = 0;
  if ((uVar29 < uVar3) && (uVar4 != 0)) {
    local_958 = 0;
    uVar26 = uVar31;
    uVar20 = uVar31;
    if (puVar25 != puVar11) {
      do {
        uVar34 = 0;
        uVar27 = (uint)uVar31;
        uVar28 = (uint)uVar26;
        if (uVar28 == 9) {
          uVar26 = uVar34;
          if ((uint)uVar20 != 0) {
            do {
              uVar28 = (int)uVar26 + 1;
              uVar33 = (ulonglong)local_954[uVar26] * 1000000000 + uVar34;
              local_954[uVar26] = (uint)uVar33;
              uVar34 = uVar33 >> 0x20;
              uVar26 = (ulonglong)uVar28;
            } while (uVar28 != (uint)uVar20);
            uVar28 = (uint)(uVar33 >> 0x20);
            if (uVar28 != 0) {
              if (local_958 < 0x73) {
                local_954[local_958] = uVar28;
                local_958 = local_958 + 1;
                uVar20 = (ulonglong)local_958;
                goto LAB_140032045;
              }
              local_218 = 0;
              local_958 = 0;
              memcpy_s(local_954,0x1cc,local_214,0);
            }
            uVar20 = (ulonglong)local_958;
          }
LAB_140032045:
          if (uVar27 != 0) {
            uVar26 = 0;
            uVar28 = 0;
            if ((int)uVar20 != 0) {
              do {
                uVar28 = (int)uVar26 + 1;
                uVar34 = local_954[uVar26] + uVar31;
                local_954[uVar26] = (uint)uVar34;
                uVar20 = (ulonglong)local_958;
                uVar31 = uVar34 >> 0x20;
                uVar27 = (uint)(uVar34 >> 0x20);
                uVar26 = (ulonglong)uVar28;
              } while (uVar28 != local_958);
              uVar28 = local_958;
              if (uVar27 == 0) goto LAB_1400320e1;
            }
            if (uVar28 < 0x73) {
              local_954[uVar28] = uVar27;
              local_958 = local_958 + 1;
              uVar20 = (ulonglong)local_958;
            }
            else {
              local_218 = 0;
              local_958 = 0;
              memcpy_s(local_954,0x1cc,local_214,0);
              uVar20 = (ulonglong)local_958;
            }
          }
LAB_1400320e1:
          uVar28 = 0;
          uVar27 = uVar28;
        }
        uVar22 = *puVar25;
        uVar28 = uVar28 + 1;
        uVar26 = (ulonglong)uVar28;
        puVar25 = (uint *)((longlong)puVar25 + 1);
        uVar27 = (uint)(byte)uVar22 + uVar27 * 10;
        uVar31 = (ulonglong)uVar27;
      } while (puVar25 != puVar11);
      if (uVar28 != 0) {
        uVar26 = uVar26 / 10;
        uVar7 = (uint)uVar26;
        uVar22 = uVar7;
        while (uVar10 = (uint)uVar20, uVar22 != 0) {
          uVar5 = (uint)uVar26;
          if (0x26 < uVar5) {
            uVar5 = 0x26;
          }
          uVar26 = (ulonglong)(uVar5 - 1);
          bVar15 = (&DAT_14005cd72)[uVar26 * 4];
          bVar1 = (&DAT_14005cd73)[uVar26 * 4];
          local_3e8 = (uint)bVar1 + (uint)bVar15;
          FUN_140028d10((undefined1 (*) [32])local_3e4,0,(ulonglong)bVar15 * 4);
          FUN_140027850((undefined8 *)(local_3e4 + bVar15),
                        (undefined8 *)
                        (&DAT_14005c460 + (ulonglong)*(ushort *)(&DAT_14005cd70 + uVar26 * 4) * 4),
                        (ulonglong)bVar1 << 2);
          uVar8 = local_954[0];
          if (local_3e8 < 2) {
            uVar26 = (ulonglong)local_3e4[0];
            if (local_3e4[0] == 0) {
LAB_1400321ce:
              local_218 = 0;
              local_958 = 0;
              _MaxCount = 0;
              puVar30 = local_214;
              goto LAB_1400324ce;
            }
            if ((local_3e4[0] == 1) || (uVar10 == 0)) goto LAB_1400324e6;
            uVar34 = 0;
            uVar20 = 0;
            do {
              uVar18 = (int)uVar20 + 1;
              uVar33 = local_954[uVar20] * uVar26 + uVar34;
              local_954[uVar20] = (uint)uVar33;
              uVar34 = uVar33 >> 0x20;
              uVar8 = (uint)(uVar33 >> 0x20);
              uVar20 = (ulonglong)uVar18;
            } while (uVar18 != uVar10);
            if (uVar8 == 0) goto LAB_1400324df;
            if (local_958 < 0x73) {
LAB_140032234:
              local_954[local_958] = uVar8;
              local_958 = local_958 + 1;
              uVar20 = (ulonglong)local_958;
              goto LAB_1400324e6;
            }
            local_218 = 0;
            local_958 = 0;
            memcpy_s(local_954,0x1cc,local_214,0);
LAB_140032281:
            bVar35 = false;
            uVar20 = (ulonglong)local_958;
          }
          else {
            puVar30 = local_3e4;
            puVar11 = local_954;
            if (uVar10 < 2) {
              uVar26 = (ulonglong)local_954[0];
              local_958 = local_3e8;
              memcpy_s(puVar11,0x1cc,puVar30,(ulonglong)local_3e8 << 2);
              if (uVar8 != 0) {
                uVar20 = (ulonglong)local_958;
                if ((uVar8 != 1) && (local_958 != 0)) {
                  uVar34 = 0;
                  uVar20 = 0;
                  do {
                    uVar10 = (int)uVar20 + 1;
                    uVar33 = local_954[uVar20] * uVar26 + uVar34;
                    local_954[uVar20] = (uint)uVar33;
                    uVar34 = uVar33 >> 0x20;
                    uVar8 = (uint)(uVar33 >> 0x20);
                    uVar20 = (ulonglong)uVar10;
                  } while (uVar10 != local_958);
                  if (uVar8 != 0) {
                    if (local_958 < 0x73) goto LAB_140032234;
                    local_218 = 0;
                    local_958 = 0;
                    memcpy_s(local_954,0x1cc,local_214,0);
                    goto LAB_140032281;
                  }
                  goto LAB_1400324df;
                }
                goto LAB_1400324e6;
              }
              goto LAB_1400321ce;
            }
            uVar8 = local_3e8;
            if (local_3e8 < uVar10) {
              puVar30 = local_954;
              uVar8 = uVar10;
              puVar11 = local_3e4;
              uVar10 = local_3e8;
            }
            local_958 = 0;
            uVar26 = 0;
            local_5b8 = 0;
            if (uVar10 != 0) {
              do {
                uVar18 = puVar11[uVar26];
                uVar6 = (uint)uVar26;
                if (uVar18 == 0) {
                  if (uVar6 == local_958) {
                    *(undefined4 *)((longlong)&local_5b4 + uVar26 * 4) = 0;
                    local_958 = uVar6 + 1;
                    local_5b8 = local_958;
                  }
                }
                else {
                  uVar20 = 0;
                  uVar24 = uVar6;
                  if (uVar8 != 0) {
                    do {
                      uVar24 = (uint)uVar26;
                      uVar34 = uVar26;
                      if (uVar24 == 0x73) break;
                      if (uVar24 == local_958) {
                        *(undefined4 *)((longlong)&local_5b4 + uVar26 * 4) = 0;
                        local_5b8 = uVar24 + 1;
                      }
                      uVar34 = (ulonglong)(uVar24 + 1);
                      uVar20 = (ulonglong)puVar30[uVar24 + -uVar6] * (ulonglong)uVar18 +
                               (ulonglong)*(uint *)((longlong)&local_5b4 + uVar26 * 4) + uVar20;
                      *(int *)((longlong)&local_5b4 + uVar26 * 4) = (int)uVar20;
                      uVar20 = uVar20 >> 0x20;
                      uVar26 = uVar34;
                      local_958 = local_5b8;
                    } while (-uVar6 + uVar24 + 1 != uVar8);
                    uVar18 = (uint)uVar20;
                    uVar24 = (uint)uVar34;
                    while ((uVar18 != 0 && (uVar24 = (uint)uVar34, uVar24 != 0x73))) {
                      uVar17 = uVar24 + 1;
                      if (uVar24 == local_958) {
                        *(undefined4 *)((longlong)&local_5b4 + uVar34 * 4) = 0;
                        local_5b8 = uVar17;
                      }
                      lVar21 = *(uint *)((longlong)&local_5b4 + uVar34 * 4) + uVar20;
                      *(int *)((longlong)&local_5b4 + uVar34 * 4) = (int)lVar21;
                      uVar18 = (uint)((ulonglong)lVar21 >> 0x20);
                      uVar20 = (ulonglong)uVar18;
                      uVar34 = (ulonglong)uVar17;
                      local_958 = local_5b8;
                      uVar24 = uVar17;
                    }
                  }
                  if (uVar24 == 0x73) {
                    local_218 = 0;
                    local_958 = 0;
                    memcpy_s(local_954,0x1cc,local_214,0);
                    uVar20 = (ulonglong)local_958;
                    bVar35 = false;
                    goto LAB_1400324eb;
                  }
                }
                uVar26 = (ulonglong)(uVar6 + 1);
              } while (uVar6 + 1 != uVar10);
            }
            puVar30 = (uint *)&local_5b4;
            _MaxCount = (ulonglong)local_958 << 2;
LAB_1400324ce:
            memcpy_s(local_954,0x1cc,puVar30,_MaxCount);
LAB_1400324df:
            uVar20 = (ulonglong)local_958;
LAB_1400324e6:
            bVar35 = true;
          }
LAB_1400324eb:
          if (!bVar35) {
            local_218 = 0;
            local_958 = 0;
            memcpy_s(local_954,0x1cc,local_214,0);
            uVar20 = (ulonglong)local_958;
            goto LAB_1400325db;
          }
          uVar22 = uVar22 - uVar5;
          uVar26 = (ulonglong)uVar22;
        }
        uVar26 = 0;
        iVar32 = uVar28 + uVar7 * -10;
        if (iVar32 != 0) {
          uVar28 = *(uint *)(&DAT_14005ce08 + (ulonglong)(iVar32 - 1) * 4);
          if (uVar28 == 0) {
LAB_140032531:
            local_218 = 0;
            local_958 = 0;
            memcpy_s(local_954,0x1cc,local_214,0);
            uVar20 = (ulonglong)local_958;
          }
          else if ((uVar28 != 1) && (uVar34 = uVar26, uVar10 != 0)) {
            do {
              uVar22 = (int)uVar34 + 1;
              uVar20 = (ulonglong)local_954[uVar34] * (ulonglong)uVar28 + uVar26;
              local_954[uVar34] = (uint)uVar20;
              uVar26 = uVar20 >> 0x20;
              uVar34 = (ulonglong)uVar22;
            } while (uVar22 != uVar10);
            uVar28 = (uint)(uVar20 >> 0x20);
            if (uVar28 == 0) {
              uVar20 = (ulonglong)local_958;
            }
            else {
              if (0x72 < local_958) goto LAB_140032531;
              local_954[local_958] = uVar28;
              local_958 = local_958 + 1;
              uVar20 = (ulonglong)local_958;
            }
          }
        }
LAB_1400325db:
        if (uVar27 != 0) {
          uVar26 = 0;
          uVar28 = 0;
          if ((int)uVar20 != 0) {
            do {
              uVar28 = (int)uVar26 + 1;
              uVar27 = local_954[uVar26];
              local_954[uVar26] = (uint)(uVar27 + uVar31);
              uVar27 = (uint)(uVar27 + uVar31 >> 0x20);
              uVar31 = (ulonglong)uVar27;
              uVar26 = (ulonglong)uVar28;
            } while (uVar28 != local_958);
            uVar20 = (ulonglong)local_958;
            uVar28 = local_958;
            if (uVar27 == 0) goto LAB_140032709;
          }
          if (uVar28 < 0x73) {
            local_954[uVar28] = uVar27;
            local_958 = local_958 + 1;
            uVar20 = (ulonglong)local_958;
          }
          else {
            local_218 = 0;
            local_958 = 0;
            memcpy_s(local_954,0x1cc,local_214,0);
            uVar20 = (ulonglong)local_958;
          }
        }
      }
    }
LAB_140032709:
    uVar28 = 1;
    local_5b4 = 1;
    local_b88 = 1;
    local_5b8 = 1;
    uVar27 = uVar4 - *param_1;
    if (-1 < (int)*param_1) {
      uVar27 = uVar4;
    }
    uVar26 = (ulonglong)uVar27 / 10;
    uVar22 = (uint)uVar26;
    uVar4 = uVar22;
    while (uVar4 != 0) {
      uVar10 = (uint)uVar26;
      uVar7 = uVar10;
      if (0x26 < uVar10) {
        uVar7 = 0x26;
      }
      uVar26 = (ulonglong)(uVar7 - 1);
      bVar15 = (&DAT_14005cd72)[uVar26 * 4];
      bVar1 = (&DAT_14005cd73)[uVar26 * 4];
      local_218 = (uint)bVar1 + (uint)bVar15;
      FUN_140028d10((undefined1 (*) [32])local_214,0,(ulonglong)bVar15 * 4);
      FUN_140027850((undefined8 *)(local_214 + bVar15),
                    (undefined8 *)
                    (&DAT_14005c460 + (ulonglong)*(ushort *)(&DAT_14005cd70 + uVar26 * 4) * 4),
                    (ulonglong)bVar1 << 2);
      if (local_218 < 2) {
        uVar26 = (ulonglong)local_214[0];
        if (local_214[0] == 0) {
          local_3e8 = 0;
          local_5b8 = 0;
          memcpy_s(&local_5b4,0x1cc,local_3e4,0);
          uVar28 = local_5b8;
          local_b88 = local_5b8;
        }
        else if ((local_214[0] != 1) && (uVar28 != 0)) {
          uVar34 = 0;
          uVar31 = 0;
          do {
            uVar4 = (int)uVar31 + 1;
            uVar33 = *(uint *)((longlong)&local_5b4 + uVar31 * 4) * uVar26 + uVar34;
            *(int *)((longlong)&local_5b4 + uVar31 * 4) = (int)uVar33;
            uVar34 = uVar33 >> 0x20;
            uVar31 = (ulonglong)uVar4;
          } while (uVar4 != uVar28);
          iVar32 = (int)(uVar33 >> 0x20);
          uVar28 = local_5b8;
          local_b88 = local_5b8;
          if (iVar32 != 0) {
            if (0x72 < local_5b8) {
              local_218 = 0;
              local_5b8 = 0;
              memcpy_s(&local_5b4,0x1cc,local_214,0);
              local_b88 = local_5b8;
              bVar35 = false;
              uVar28 = local_5b8;
              goto LAB_140032b86;
            }
            *(int *)((longlong)&local_5b4 + (ulonglong)local_5b8 * 4) = iVar32;
            local_5b8 = local_5b8 + 1;
            uVar28 = local_5b8;
            local_b88 = local_5b8;
          }
        }
        bVar35 = true;
      }
      else {
        puVar30 = local_214;
        puVar11 = (uint *)&local_5b4;
        if (uVar28 < 2) {
          uVar4 = (uint)local_5b4;
          uVar26 = local_5b4 & 0xffffffff;
          local_5b8 = local_218;
          memcpy_s(puVar11,0x1cc,puVar30,(ulonglong)local_218 << 2);
          if (uVar4 == 0) {
            local_218 = 0;
            local_5b8 = 0;
            memcpy_s(&local_5b4,0x1cc,local_214,0);
          }
          else if ((uVar4 != 1) && (local_5b8 != 0)) {
            uVar34 = 0;
            uVar31 = 0;
            do {
              uVar4 = (int)uVar31 + 1;
              uVar33 = *(uint *)((longlong)&local_5b4 + uVar31 * 4) * uVar26 + uVar34;
              *(int *)((longlong)&local_5b4 + uVar31 * 4) = (int)uVar33;
              uVar34 = uVar33 >> 0x20;
              uVar31 = (ulonglong)uVar4;
            } while (uVar4 != local_5b8);
            iVar32 = (int)(uVar33 >> 0x20);
            if (iVar32 != 0) {
              if (0x72 < local_5b8) {
                local_218 = 0;
                local_5b8 = 0;
                memcpy_s(&local_5b4,0x1cc,local_214,0);
                bVar35 = false;
                local_b88 = local_5b8;
                uVar28 = local_5b8;
                goto LAB_140032b86;
              }
              *(int *)((longlong)&local_5b4 + (ulonglong)local_5b8 * 4) = iVar32;
              local_5b8 = local_5b8 + 1;
            }
          }
        }
        else {
          uVar5 = local_218;
          if (local_218 < uVar28) {
            uVar5 = uVar28;
            puVar30 = (uint *)&local_5b4;
            uVar28 = local_218;
            puVar11 = local_214;
          }
          local_5b8 = 0;
          uVar26 = 0;
          local_3e8 = 0;
          uVar10 = uVar4;
          if (uVar28 != 0) {
            do {
              uVar4 = puVar11[uVar26];
              uVar8 = (uint)uVar26;
              if (uVar4 == 0) {
                if (uVar8 == local_5b8) {
                  local_3e4[uVar26] = 0;
                  local_5b8 = uVar8 + 1;
                  local_3e8 = local_5b8;
                }
              }
              else {
                uVar31 = 0;
                uVar18 = uVar8;
                if (uVar5 != 0) {
                  do {
                    uVar18 = (uint)uVar26;
                    uVar34 = uVar26;
                    if (uVar18 == 0x73) break;
                    if (uVar18 == local_5b8) {
                      local_3e4[uVar26] = 0;
                      local_3e8 = uVar18 + 1;
                    }
                    uVar34 = (ulonglong)(uVar18 + 1);
                    uVar31 = (ulonglong)puVar30[uVar18 + -uVar8] * (ulonglong)uVar4 + uVar31 +
                             (ulonglong)local_3e4[uVar26];
                    local_3e4[uVar26] = (uint)uVar31;
                    uVar31 = uVar31 >> 0x20;
                    uVar26 = uVar34;
                    local_5b8 = local_3e8;
                  } while (-uVar8 + uVar18 + 1 != uVar5);
                  uVar18 = (uint)uVar34;
                  uVar4 = (uint)uVar31;
                  while (uVar4 != 0) {
                    uVar4 = (uint)uVar34;
                    if (uVar4 == 0x73) goto LAB_140032c0b;
                    uVar18 = uVar4 + 1;
                    if (uVar4 == local_5b8) {
                      local_3e4[uVar34] = 0;
                      local_3e8 = uVar18;
                    }
                    uVar4 = local_3e4[uVar34];
                    local_3e4[uVar34] = (uint)(uVar4 + uVar31);
                    uVar4 = (uint)(uVar4 + uVar31 >> 0x20);
                    uVar31 = (ulonglong)uVar4;
                    uVar34 = (ulonglong)uVar18;
                    local_5b8 = local_3e8;
                  }
                }
                if (uVar18 == 0x73) {
LAB_140032c0b:
                  local_5b8 = 0;
                  memcpy_s(&local_5b4,0x1cc,local_b24,0);
                  local_b88 = local_5b8;
                  bVar35 = false;
                  uVar28 = local_5b8;
                  goto LAB_140032b86;
                }
              }
              uVar26 = (ulonglong)(uVar8 + 1);
            } while (uVar8 + 1 != uVar28);
          }
          memcpy_s(&local_5b4,0x1cc,local_3e4,(ulonglong)local_5b8 << 2);
        }
        bVar35 = true;
        uVar28 = local_5b8;
        local_b88 = local_5b8;
      }
LAB_140032b86:
      if (!bVar35) goto LAB_140032cc9;
      uVar4 = uVar10 - uVar7;
      uVar26 = (ulonglong)uVar4;
    }
    uVar26 = 0;
    iVar32 = uVar27 + uVar22 * -10;
    if (iVar32 != 0) {
      uVar4 = *(uint *)(&DAT_14005ce08 + (ulonglong)(iVar32 - 1) * 4);
      if (uVar4 == 0) {
        local_5b8 = 0;
        memcpy_s(&local_5b4,0x1cc,local_b24,0);
        uVar28 = local_5b8;
        local_b88 = local_5b8;
      }
      else if ((uVar4 != 1) && (uVar31 = uVar26, uVar28 != 0)) {
        do {
          uVar27 = (int)uVar31 + 1;
          uVar34 = (ulonglong)*(uint *)((longlong)&local_5b4 + uVar31 * 4) * (ulonglong)uVar4 +
                   uVar26;
          *(int *)((longlong)&local_5b4 + uVar31 * 4) = (int)uVar34;
          uVar26 = uVar34 >> 0x20;
          uVar31 = (ulonglong)uVar27;
        } while (uVar27 != uVar28);
        iVar32 = (int)(uVar34 >> 0x20);
        uVar28 = local_5b8;
        local_b88 = local_5b8;
        if (iVar32 != 0) {
          if (0x72 < local_5b8) {
LAB_140032cc9:
            local_5b8 = 0;
            memcpy_s(&local_5b4,0x1cc,local_b24,0);
            uVar4 = param_1[0xc2];
            if (*(char *)(param_2 + 1) == '\0') {
              puVar30 = (uint *)FUN_140030de4(param_2);
              *puVar30 = -(uint)((char)uVar4 != '\0') & 0x80000000;
            }
            else {
              puVar13 = (ulonglong *)FUN_140030da8(param_2);
              *puVar13 = -(ulonglong)((char)uVar4 != '\0') & 0x8000000000000000;
            }
            return 2;
          }
          *(int *)((longlong)&local_5b4 + (ulonglong)local_5b8 * 4) = iVar32;
          local_5b8 = local_5b8 + 1;
          uVar28 = local_5b8;
          local_b88 = local_5b8;
        }
      }
    }
    uVar4 = 0;
    iVar32 = (int)uVar20;
    uVar22 = 0;
    uVar27 = uVar22;
    if (iVar32 != 0) {
      iVar9 = 0x1f;
      bVar35 = local_954[iVar32 - 1U] != 0;
      if (bVar35) {
        for (; local_954[iVar32 - 1U] >> iVar9 == 0; iVar9 = iVar9 + -1) {
        }
      }
      if (bVar35) {
        uVar27 = iVar9 + 1;
      }
      uVar27 = (iVar32 - 1U) * 0x20 + uVar27;
    }
    if (uVar28 != 0) {
      puVar30 = (uint *)((longlong)&local_5b4 + (ulonglong)(uVar28 - 1) * 4);
      iVar9 = 0x1f;
      bVar35 = *puVar30 != 0;
      if (bVar35) {
        for (; *puVar30 >> iVar9 == 0; iVar9 = iVar9 + -1) {
        }
      }
      uVar4 = uVar22;
      if (bVar35) {
        uVar4 = iVar9 + 1;
      }
      uVar4 = (uVar28 - 1) * 0x20 + uVar4;
    }
    uVar4 = -(uint)(uVar27 < uVar4) & uVar4 - uVar27;
    if (uVar4 != 0) {
      sVar2 = (sbyte)(uVar4 & 0x1f);
      bVar15 = 0x20 - sVar2;
      uVar7 = uVar4 >> 5;
      uVar27 = (1 << (bVar15 & 0x3f)) - 1;
      iVar9 = 0x1f;
      bVar35 = local_954[iVar32 - 1] != 0;
      if (bVar35) {
        for (; local_954[iVar32 - 1] >> iVar9 == 0; iVar9 = iVar9 + -1) {
        }
      }
      if (bVar35) {
        uVar22 = iVar9 + 1;
      }
      if ((uVar7 + iVar32 < 0x74) &&
         (uVar22 = (0x20 - uVar22 < (uVar4 & 0x1f)) + uVar7 + iVar32, uVar22 < 0x74)) {
        uVar10 = uVar22 - 1;
        if (uVar10 != uVar7 - 1) {
          while( true ) {
            uVar28 = uVar10 - uVar7;
            if (uVar28 < (uint)uVar20) {
              uVar5 = local_954[uVar28];
            }
            else {
              uVar5 = 0;
            }
            if (uVar28 - 1 < (uint)uVar20) {
              uVar28 = local_954[uVar28 - 1];
            }
            else {
              uVar28 = 0;
            }
            local_954[uVar10] = (uVar28 & ~uVar27) >> (bVar15 & 0x1f) | (uVar5 & uVar27) << sVar2;
            uVar10 = uVar10 - 1;
            uVar28 = local_b88;
            if (uVar10 == uVar7 - 1) break;
            uVar20 = (ulonglong)local_958;
          }
        }
        uVar26 = 0;
        local_958 = uVar22;
        if (uVar7 != 0) {
          do {
            uVar27 = (int)uVar26 + 1;
            local_954[uVar26] = 0;
            uVar26 = (ulonglong)uVar27;
          } while (uVar27 != uVar7);
        }
      }
      else {
        local_958 = 0;
        memcpy_s(local_954,0x1cc,local_b24,0);
      }
      uVar20 = (ulonglong)local_958;
    }
    uVar26 = 0xffffffff;
    uVar3 = uVar3 - uVar29;
    uVar27 = uVar3;
    if (uVar29 != 0) {
      if (uVar3 < uVar4) {
        bVar35 = true;
        goto LAB_140033168;
      }
      uVar27 = uVar3 - uVar4;
    }
    uVar22 = (uint)uVar20;
    if (uVar28 < uVar22) {
LAB_140032f4e:
      bVar35 = false;
    }
    else {
      uVar7 = uVar22;
      if (uVar22 < uVar28) {
        bVar35 = true;
      }
      else {
        do {
          uVar7 = uVar7 - 1;
          if (uVar7 == 0xffffffff) goto LAB_140032f4e;
          uVar28 = *(uint *)((longlong)&local_5b4 + (ulonglong)uVar7 * 4);
        } while (local_954[uVar7] == uVar28);
        bVar35 = local_954[uVar7] <= uVar28;
      }
    }
    iVar32 = 0;
    if (bVar35) {
      uVar4 = uVar4 + 1;
    }
    uVar7 = uVar27 >> 5;
    sVar2 = (sbyte)(uVar27 & 0x1f);
    bVar15 = 0x20 - sVar2;
    uVar28 = (int)(1L << (bVar15 & 0x3f)) - 1;
    iVar9 = 0x1f;
    bVar35 = local_954[uVar22 - 1] != 0;
    if (bVar35) {
      for (; local_954[uVar22 - 1] >> iVar9 == 0; iVar9 = iVar9 + -1) {
      }
    }
    if (bVar35) {
      iVar32 = iVar9 + 1;
    }
    if ((uVar7 + uVar22 < 0x74) &&
       (uVar22 = (0x20U - iVar32 < (uVar27 & 0x1f)) + uVar7 + uVar22, uVar22 < 0x74)) {
      uVar27 = uVar22 - 1;
      if (uVar27 != uVar7 - 1) {
        while( true ) {
          uVar10 = uVar27 - uVar7;
          if (uVar10 < (uint)uVar20) {
            uVar5 = local_954[uVar10];
          }
          else {
            uVar5 = 0;
          }
          if (uVar10 - 1 < (uint)uVar20) {
            uVar10 = local_954[uVar10 - 1];
          }
          else {
            uVar10 = 0;
          }
          local_954[uVar27] = (uVar10 & ~uVar28) >> (bVar15 & 0x1f) | (uVar5 & uVar28) << sVar2;
          uVar27 = uVar27 - 1;
          if (uVar27 == uVar7 - 1) break;
          uVar20 = (ulonglong)local_958;
        }
      }
      uVar26 = 0;
      local_958 = uVar22;
      if (uVar7 != 0) {
        do {
          local_954[uVar26] = 0;
          uVar27 = (int)uVar26 + 1;
          uVar26 = (ulonglong)uVar27;
        } while (uVar27 != uVar7);
      }
    }
    else {
      local_958 = 0;
      memcpy_s(local_954,0x1cc,local_b24,0);
    }
    uVar26 = FUN_140033260(&local_958,&local_5b8);
    bVar35 = local_958 == 0;
    if (uVar26 < 0x100000000) {
      iVar32 = 0x1f;
      uVar27 = (uint)uVar26;
      if (uVar27 != 0) {
        for (; uVar27 >> iVar32 == 0; iVar32 = iVar32 + -1) {
        }
      }
      if (uVar27 == 0) {
        uVar27 = 0;
      }
      else {
        uVar27 = iVar32 + 1;
      }
    }
    else {
      iVar32 = 0x1f;
      uVar27 = (uint)(uVar26 >> 0x20);
      if (uVar27 != 0) {
        for (; uVar27 >> iVar32 == 0; iVar32 = iVar32 + -1) {
        }
      }
      if (uVar27 == 0) {
        iVar32 = 0;
      }
      else {
        iVar32 = iVar32 + 1;
      }
      uVar27 = iVar32 + 0x20;
    }
    if (uVar3 < uVar27) {
      bVar15 = (char)uVar27 - (byte)uVar3;
      if ((bVar35) && ((uVar26 & (1L << (bVar15 & 0x3f)) - 1U) == 0)) {
        bVar35 = true;
      }
      else {
        bVar35 = false;
      }
      uVar26 = uVar26 >> (bVar15 & 0x3f);
    }
    uVar27 = 0;
    if (uVar16 != 0) {
      uVar27 = local_784[0];
    }
    uVar31 = 0;
    if (1 < uVar16) {
      uVar31 = (ulonglong)local_784[1];
    }
    uVar4 = ~uVar4;
    if (uVar29 != 0) {
      uVar4 = uVar29 - 2;
    }
    uVar14 = FUN_140030e20(uVar26 + ((uVar31 << 0x20) + (ulonglong)uVar27 << ((byte)uVar3 & 0x3f)),
                           uVar4,CONCAT71((int7)(uVar31 >> 8),(char)param_1[0xc2]),bVar35,param_2);
  }
  else {
    bVar35 = uVar4 != 0;
LAB_140033168:
    uVar14 = FUN_1400311cc(&local_788,uVar29,CONCAT71((int7)(uVar26 >> 8),(char)param_1[0xc2]),
                           bVar35,param_2);
  }
  return uVar14;
}

