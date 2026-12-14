// FUN_140035adc @ 140035adc

uint FUN_140035adc(longlong *param_1,longlong *param_2,uint param_3,byte param_4)

{
  short sVar1;
  ushort *puVar2;
  short *psVar3;
  ushort *puVar4;
  longlong *plVar5;
  byte bVar6;
  int iVar7;
  ulong *puVar8;
  byte bVar9;
  uint uVar10;
  uint uVar11;
  ushort uVar12;
  byte bVar13;
  uint uVar14;
  int local_a8;
  
  puVar2 = (ushort *)*param_2;
  if (puVar2 == (ushort *)0x0) {
    puVar8 = __doserrno();
    *puVar8 = 0x16;
    FUN_14002d030();
LAB_140035b55:
    if ((longlong *)param_2[1] != (longlong *)0x0) {
      *(longlong *)param_2[1] = *param_2;
    }
    return 0;
  }
  if ((param_3 != 0) && (0x22 < param_3 - 2)) {
    *(undefined1 *)(param_1 + 6) = 1;
    *(undefined4 *)((longlong)param_1 + 0x2c) = 0x16;
    FUN_14002cf64((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0,param_1);
    goto LAB_140035b55;
  }
  uVar12 = *puVar2;
  *param_2 = (longlong)(puVar2 + 1);
  bVar13 = param_4 | 2;
  if (uVar12 != 0x2d) {
    bVar13 = param_4;
  }
  if ((uVar12 - 0x2b & 0xfffd) == 0) {
    uVar12 = puVar2[1];
    *param_2 = (longlong)(puVar2 + 2);
  }
  local_a8 = 0xa66;
  uVar10 = param_3;
  if ((param_3 & 0xffffffef) != 0) goto LAB_140035f0f;
  if (uVar12 < 0x30) goto LAB_140035e7b;
  iVar7 = 0x30;
  if (uVar12 < 0x3a) {
LAB_140035cc1:
    iVar7 = (uint)uVar12 - iVar7;
LAB_140035e76:
    if (iVar7 == -1) goto LAB_140035e7b;
LAB_140035e9d:
    if (iVar7 != 0) goto LAB_140035f00;
    psVar3 = (short *)*param_2;
    sVar1 = *psVar3;
    *param_2 = (longlong)(psVar3 + 1);
    if ((sVar1 - 0x58U & 0xffdf) != 0) {
      *param_2 = (longlong)psVar3;
      uVar10 = 8;
      if (param_3 != 0) {
        uVar10 = param_3;
      }
      if ((sVar1 != 0) && (*psVar3 != sVar1)) {
        puVar8 = __doserrno();
        *puVar8 = 0x16;
        FUN_14002d030();
      }
      goto LAB_140035f0f;
    }
    uVar12 = psVar3[1];
    *param_2 = (longlong)(psVar3 + 2);
    uVar10 = 0x10;
  }
  else {
    if (uVar12 < 0xff10) {
      if (0x65f < uVar12) {
        if (uVar12 < 0x66a) {
          iVar7 = uVar12 - 0x660;
          goto LAB_140035e76;
        }
        if (0x6ef < uVar12) {
          if (uVar12 < 0x6fa) {
            iVar7 = uVar12 - 0x6f0;
            goto LAB_140035e76;
          }
          if (0x965 < uVar12) {
            if (uVar12 < 0x970) {
              iVar7 = uVar12 - 0x966;
              goto LAB_140035e76;
            }
            if (0x9e5 < uVar12) {
              if (uVar12 < 0x9f0) {
                iVar7 = uVar12 - 0x9e6;
                goto LAB_140035e76;
              }
              if ((0xa65 < uVar12) &&
                 ((iVar7 = local_a8, uVar12 < 0xa70 ||
                  ((iVar7 = 0xae6, 0xae5 < uVar12 &&
                   ((uVar12 < 0xaf0 ||
                    ((iVar7 = 0xb66, 0xb65 < uVar12 &&
                     ((uVar12 < 0xb70 ||
                      ((iVar7 = 0xc66, 0xc65 < uVar12 &&
                       ((uVar12 < 0xc70 ||
                        ((iVar7 = 0xce6, 0xce5 < uVar12 &&
                         ((uVar12 < 0xcf0 ||
                          ((iVar7 = 0xd66, 0xd65 < uVar12 &&
                           ((uVar12 < 0xd70 ||
                            ((iVar7 = 0xe50, 0xe4f < uVar12 &&
                             ((uVar12 < 0xe5a ||
                              ((iVar7 = 0xed0, 0xecf < uVar12 &&
                               ((uVar12 < 0xeda ||
                                ((iVar7 = 0xf20, 0xf1f < uVar12 &&
                                 ((uVar12 < 0xf2a ||
                                  ((iVar7 = 0x1040, 0x103f < uVar12 &&
                                   ((uVar12 < 0x104a ||
                                    ((iVar7 = 0x17e0, 0x17df < uVar12 &&
                                     ((uVar12 < 0x17ea ||
                                      (iVar7 = 0x1810, (ushort)(uVar12 + 0xe7f0) < 10)))))))))))))))
                               ))))))))))))))))))))))))))))) goto LAB_140035cc1;
            }
          }
        }
      }
    }
    else if (uVar12 < 0xff1a) {
      iVar7 = uVar12 - 0xff10;
      goto LAB_140035e76;
    }
LAB_140035e7b:
    uVar10 = (uint)uVar12;
    if ((uVar12 - 0x41 < 0x1a) || (uVar12 - 0x61 < 0x1a)) {
      if (uVar12 - 0x61 < 0x1a) {
        uVar10 = uVar12 - 0x20;
      }
      iVar7 = uVar10 - 0x37;
      goto LAB_140035e9d;
    }
LAB_140035f00:
    uVar10 = 10;
  }
  if (param_3 != 0) {
    uVar10 = param_3;
  }
LAB_140035f0f:
  uVar14 = 0;
  do {
    if (uVar12 < 0x30) goto LAB_1400360de;
    if (uVar12 < 0x3a) {
      uVar11 = uVar12 - 0x30;
LAB_1400360d9:
      if (uVar11 == 0xffffffff) goto LAB_1400360de;
    }
    else {
      if (uVar12 < 0xff10) {
        if (0x65f < uVar12) {
          if (uVar12 < 0x66a) {
            uVar11 = uVar12 - 0x660;
            goto LAB_1400360d9;
          }
          if (0x6ef < uVar12) {
            iVar7 = 0x6f0;
            if (uVar12 < 0x6fa) {
LAB_140035f87:
              uVar11 = (uint)uVar12 - iVar7;
              goto LAB_1400360d9;
            }
            if (0x965 < uVar12) {
              iVar7 = 0x966;
              if (uVar12 < 0x970) goto LAB_140035f87;
              if (0x9e5 < uVar12) {
                iVar7 = 0x9e6;
                if (uVar12 < 0x9f0) goto LAB_140035f87;
                if (0xa65 < uVar12) {
                  iVar7 = local_a8;
                  if (uVar12 < 0xa70) goto LAB_140035f87;
                  iVar7 = 0xae6;
                  if (0xae5 < uVar12) {
                    if (uVar12 < 0xaf0) goto LAB_140035f87;
                    iVar7 = 0xb66;
                    if (0xb65 < uVar12) {
                      if (uVar12 < 0xb70) goto LAB_140035f87;
                      iVar7 = 0xc66;
                      if (0xc65 < uVar12) {
                        if (uVar12 < 0xc70) goto LAB_140035f87;
                        iVar7 = 0xce6;
                        if (0xce5 < uVar12) {
                          if (uVar12 < 0xcf0) goto LAB_140035f87;
                          iVar7 = 0xd66;
                          if (0xd65 < uVar12) {
                            if (uVar12 < 0xd70) goto LAB_140035f87;
                            iVar7 = 0xe50;
                            if (0xe4f < uVar12) {
                              if (uVar12 < 0xe5a) goto LAB_140035f87;
                              iVar7 = 0xed0;
                              if (0xecf < uVar12) {
                                if (uVar12 < 0xeda) goto LAB_140035f87;
                                iVar7 = 0xf20;
                                if (0xf1f < uVar12) {
                                  if (uVar12 < 0xf2a) goto LAB_140035f87;
                                  iVar7 = 0x1040;
                                  if (0x103f < uVar12) {
                                    if (uVar12 < 0x104a) goto LAB_140035f87;
                                    iVar7 = 0x17e0;
                                    if (0x17df < uVar12) {
                                      if (uVar12 < 0x17ea) goto LAB_140035f87;
                                      if ((ushort)(uVar12 + 0xe7f0) < 10) {
                                        uVar11 = uVar12 - 0x1810;
                                        goto LAB_1400360d9;
                                      }
                                    }
                                  }
                                }
                              }
                            }
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
      else if (uVar12 < 0xff1a) {
        uVar11 = uVar12 - 0xff10;
        goto LAB_1400360d9;
      }
LAB_1400360de:
      uVar11 = (uint)uVar12;
      if (((uVar12 < 0x41) || (0x5a < uVar12)) && ((uVar11 < 0x61 || (0x7a < uVar12)))) {
        uVar11 = 0xffffffff;
      }
      else {
        if ((ushort)(uVar12 - 0x61) < 0x1a) {
          uVar11 = uVar11 - 0x20;
        }
        uVar11 = uVar11 - 0x37;
      }
    }
    puVar4 = (ushort *)*param_2;
    if (uVar10 <= uVar11) break;
    uVar12 = *puVar4;
    uVar11 = uVar14 * uVar10 + uVar11;
    *param_2 = (longlong)(puVar4 + 1);
    bVar13 = bVar13 | (uVar11 < uVar14 * uVar10 || (uint)(0xffffffff / (ulonglong)uVar10) < uVar14)
                      << 2 | 8U;
    uVar14 = uVar11;
  } while( true );
  *param_2 = (longlong)(puVar4 + -1);
  if ((uVar12 != 0) && (puVar4[-1] != uVar12)) {
    puVar8 = __doserrno();
    *puVar8 = 0x16;
    FUN_14002d030();
  }
  if ((bVar13 & 8) == 0) {
    *param_2 = (longlong)puVar2;
    if ((undefined8 *)param_2[1] == (undefined8 *)0x0) {
      return 0;
    }
    *(undefined8 *)param_2[1] = puVar2;
    return 0;
  }
  if ((bVar13 & 4) == 0) {
    if ((bVar13 & 1) == 0) {
      if ((bVar13 & 2) == 0) goto LAB_140036224;
LAB_140036221:
      uVar14 = -uVar14;
      goto LAB_140036224;
    }
    if ((bVar13 & 2) == 0) {
      if (uVar14 < 0x80000000) goto LAB_140036224;
    }
    else if (uVar14 < 0x80000001) goto LAB_140036221;
    bVar9 = 1;
    bVar6 = bVar13;
  }
  else {
    bVar9 = bVar13;
    bVar6 = 1;
  }
  *(undefined1 *)(param_1 + 6) = 1;
  *(undefined4 *)((longlong)param_1 + 0x2c) = 0x22;
  if ((bVar6 & bVar9) != 0) {
    plVar5 = (longlong *)param_2[1];
    if ((bVar13 & 2) != 0) {
      if (plVar5 != (longlong *)0x0) {
        *plVar5 = *param_2;
      }
      return 0x80000000;
    }
    if (plVar5 != (longlong *)0x0) {
      *plVar5 = *param_2;
      return 0x7fffffff;
    }
    return 0x7fffffff;
  }
  uVar14 = 0xffffffff;
LAB_140036224:
  if ((longlong *)param_2[1] != (longlong *)0x0) {
    *(longlong *)param_2[1] = *param_2;
    return uVar14;
  }
  return uVar14;
}

