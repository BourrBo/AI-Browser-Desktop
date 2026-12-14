// FUN_14003f3d4 @ 14003f3d4

uint FUN_14003f3d4(longlong *param_1,longlong *param_2,uint param_3,byte param_4)

{
  short sVar1;
  wint_t *pwVar2;
  short *psVar3;
  ushort *puVar4;
  longlong *plVar5;
  byte bVar6;
  int iVar7;
  ulong *puVar8;
  byte bVar9;
  uint uVar10;
  uint uVar11;
  wint_t _C;
  byte bVar12;
  uint uVar13;
  int local_a8;
  
  pwVar2 = (wint_t *)*param_2;
  if (pwVar2 == (wint_t *)0x0) {
    puVar8 = __doserrno();
    *puVar8 = 0x16;
    FUN_14002d030();
LAB_14003f450:
    if ((longlong *)param_2[1] != (longlong *)0x0) {
      *(longlong *)param_2[1] = *param_2;
    }
    return 0;
  }
  if ((param_3 != 0) && (0x22 < param_3 - 2)) {
    *(undefined1 *)(param_1 + 6) = 1;
    *(undefined4 *)((longlong)param_1 + 0x2c) = 0x16;
    FUN_14002cf64((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0,param_1);
    goto LAB_14003f450;
  }
  _C = *pwVar2;
  *param_2 = (longlong)(pwVar2 + 1);
  if ((char)param_1[5] == '\0') {
    FUN_140039d50(param_1);
  }
  while (iVar7 = iswctype(_C,8), iVar7 != 0) {
    _C = *(wint_t *)*param_2;
    *param_2 = (longlong)((wint_t *)*param_2 + 1);
  }
  bVar12 = param_4 | 2;
  if (_C != 0x2d) {
    bVar12 = param_4;
  }
  if ((_C - 0x2b & 0xfffd) == 0) {
    _C = *(ushort *)*param_2;
    *param_2 = (longlong)((ushort *)*param_2 + 1);
  }
  local_a8 = 0xae6;
  uVar10 = param_3;
  if ((param_3 & 0xffffffef) != 0) goto LAB_14003f80c;
  if (_C < 0x30) goto LAB_14003f791;
  iVar7 = 0x30;
  if (_C < 0x3a) {
LAB_14003f5d6:
    iVar7 = (uint)_C - iVar7;
LAB_14003f78c:
    if (iVar7 == -1) goto LAB_14003f791;
LAB_14003f7b7:
    if (iVar7 != 0) goto LAB_14003f866;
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
      goto LAB_14003f80c;
    }
    _C = psVar3[1];
    *param_2 = (longlong)(psVar3 + 2);
    uVar10 = 0x10;
  }
  else {
    if (_C < 0xff10) {
      if (0x65f < _C) {
        if (_C < 0x66a) {
          iVar7 = _C - 0x660;
          goto LAB_14003f78c;
        }
        if (0x6ef < _C) {
          if (_C < 0x6fa) {
            iVar7 = _C - 0x6f0;
            goto LAB_14003f78c;
          }
          if (0x965 < _C) {
            if (_C < 0x970) {
              iVar7 = _C - 0x966;
              goto LAB_14003f78c;
            }
            if (0x9e5 < _C) {
              if (_C < 0x9f0) {
                iVar7 = _C - 0x9e6;
                goto LAB_14003f78c;
              }
              if (0xa65 < _C) {
                if (_C < 0xa70) {
                  iVar7 = _C - 0xa66;
                  goto LAB_14003f78c;
                }
                if ((0xae5 < _C) &&
                   ((iVar7 = local_a8, _C < 0xaf0 ||
                    ((iVar7 = 0xb66, 0xb65 < _C &&
                     ((_C < 0xb70 ||
                      ((iVar7 = 0xc66, 0xc65 < _C &&
                       ((_C < 0xc70 ||
                        ((iVar7 = 0xce6, 0xce5 < _C &&
                         ((_C < 0xcf0 ||
                          ((iVar7 = 0xd66, 0xd65 < _C &&
                           ((_C < 0xd70 ||
                            ((iVar7 = 0xe50, 0xe4f < _C &&
                             ((_C < 0xe5a ||
                              ((iVar7 = 0xed0, 0xecf < _C &&
                               ((_C < 0xeda ||
                                ((iVar7 = 0xf20, 0xf1f < _C &&
                                 ((_C < 0xf2a ||
                                  ((iVar7 = 0x1040, 0x103f < _C &&
                                   ((_C < 0x104a ||
                                    ((iVar7 = 0x17e0, 0x17df < _C &&
                                     ((_C < 0x17ea || (iVar7 = 0x1810, (ushort)(_C + 0xe7f0) < 10)))
                                     ))))))))))))))))))))))))))))))))))))) goto LAB_14003f5d6;
              }
            }
          }
        }
      }
    }
    else if (_C < 0xff1a) {
      iVar7 = _C - 0xff10;
      goto LAB_14003f78c;
    }
LAB_14003f791:
    uVar10 = (uint)_C;
    if ((_C - 0x41 < 0x1a) || (_C - 0x61 < 0x1a)) {
      if (_C - 0x61 < 0x1a) {
        uVar10 = _C - 0x20;
      }
      iVar7 = uVar10 - 0x37;
      goto LAB_14003f7b7;
    }
LAB_14003f866:
    uVar10 = 10;
  }
  if (param_3 != 0) {
    uVar10 = param_3;
  }
LAB_14003f80c:
  uVar13 = 0;
  do {
    if (_C < 0x30) goto LAB_14003f9fb;
    if (_C < 0x3a) {
      uVar11 = _C - 0x30;
LAB_14003f9f6:
      if (uVar11 == 0xffffffff) goto LAB_14003f9fb;
    }
    else {
      if (_C < 0xff10) {
        if (0x65f < _C) {
          if (_C < 0x66a) {
            uVar11 = _C - 0x660;
            goto LAB_14003f9f6;
          }
          if (0x6ef < _C) {
            iVar7 = 0x6f0;
            if (_C < 0x6fa) {
LAB_14003f8aa:
              uVar11 = (uint)_C - iVar7;
              goto LAB_14003f9f6;
            }
            if (0x965 < _C) {
              iVar7 = 0x966;
              if (_C < 0x970) goto LAB_14003f8aa;
              if (0x9e5 < _C) {
                iVar7 = 0x9e6;
                if (_C < 0x9f0) goto LAB_14003f8aa;
                if (0xa65 < _C) {
                  iVar7 = 0xa66;
                  if (_C < 0xa70) goto LAB_14003f8aa;
                  if (0xae5 < _C) {
                    iVar7 = local_a8;
                    if (_C < 0xaf0) goto LAB_14003f8aa;
                    iVar7 = 0xb66;
                    if (0xb65 < _C) {
                      if (_C < 0xb70) goto LAB_14003f8aa;
                      iVar7 = 0xc66;
                      if (0xc65 < _C) {
                        if (_C < 0xc70) goto LAB_14003f8aa;
                        iVar7 = 0xce6;
                        if (0xce5 < _C) {
                          if (_C < 0xcf0) goto LAB_14003f8aa;
                          iVar7 = 0xd66;
                          if (0xd65 < _C) {
                            if (_C < 0xd70) goto LAB_14003f8aa;
                            iVar7 = 0xe50;
                            if (0xe4f < _C) {
                              if (_C < 0xe5a) goto LAB_14003f8aa;
                              iVar7 = 0xed0;
                              if (0xecf < _C) {
                                if (_C < 0xeda) goto LAB_14003f8aa;
                                iVar7 = 0xf20;
                                if (0xf1f < _C) {
                                  if (_C < 0xf2a) goto LAB_14003f8aa;
                                  iVar7 = 0x1040;
                                  if (0x103f < _C) {
                                    if (_C < 0x104a) goto LAB_14003f8aa;
                                    iVar7 = 0x17e0;
                                    if (0x17df < _C) {
                                      if (_C < 0x17ea) goto LAB_14003f8aa;
                                      if ((ushort)(_C + 0xe7f0) < 10) {
                                        uVar11 = _C - 0x1810;
                                        goto LAB_14003f9f6;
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
      else if (_C < 0xff1a) {
        uVar11 = _C - 0xff10;
        goto LAB_14003f9f6;
      }
LAB_14003f9fb:
      uVar11 = (uint)_C;
      if (((_C < 0x41) || (0x5a < _C)) && ((uVar11 < 0x61 || (0x7a < _C)))) {
        uVar11 = 0xffffffff;
      }
      else {
        if ((ushort)(_C - 0x61) < 0x1a) {
          uVar11 = uVar11 - 0x20;
        }
        uVar11 = uVar11 - 0x37;
      }
    }
    puVar4 = (ushort *)*param_2;
    if (uVar10 <= uVar11) break;
    _C = *puVar4;
    uVar11 = uVar13 * uVar10 + uVar11;
    *param_2 = (longlong)(puVar4 + 1);
    bVar12 = bVar12 | (uVar11 < uVar13 * uVar10 || (uint)(0xffffffff / (ulonglong)uVar10) < uVar13)
                      << 2 | 8U;
    uVar13 = uVar11;
  } while( true );
  *param_2 = (longlong)(puVar4 + -1);
  if ((_C != 0) && (puVar4[-1] != _C)) {
    puVar8 = __doserrno();
    *puVar8 = 0x16;
    FUN_14002d030();
  }
  if ((bVar12 & 8) == 0) {
    *param_2 = (longlong)pwVar2;
    if ((undefined8 *)param_2[1] == (undefined8 *)0x0) {
      return 0;
    }
    *(undefined8 *)param_2[1] = pwVar2;
    return 0;
  }
  if ((bVar12 & 4) == 0) {
    if ((bVar12 & 1) == 0) {
      if ((bVar12 & 2) == 0) goto LAB_14003fb41;
LAB_14003fb3e:
      uVar13 = -uVar13;
      goto LAB_14003fb41;
    }
    if ((bVar12 & 2) == 0) {
      if (uVar13 < 0x80000000) goto LAB_14003fb41;
    }
    else if (uVar13 < 0x80000001) goto LAB_14003fb3e;
    bVar9 = 1;
    bVar6 = bVar12;
  }
  else {
    bVar9 = bVar12;
    bVar6 = 1;
  }
  *(undefined1 *)(param_1 + 6) = 1;
  *(undefined4 *)((longlong)param_1 + 0x2c) = 0x22;
  if ((bVar6 & bVar9) != 0) {
    plVar5 = (longlong *)param_2[1];
    if ((bVar12 & 2) != 0) {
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
  uVar13 = 0xffffffff;
LAB_14003fb41:
  if ((longlong *)param_2[1] != (longlong *)0x0) {
    *(longlong *)param_2[1] = *param_2;
    return uVar13;
  }
  return uVar13;
}

