// FUN_14004b894 @ 14004b894

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

uint FUN_14004b894(wchar_t *param_1)

{
  __acrt_ptd *p_Var1;
  short *psVar2;
  bool bVar3;
  int iVar4;
  ulong uVar5;
  uint uVar6;
  __acrt_ptd *p_Var7;
  undefined7 extraout_var;
  undefined7 extraout_var_00;
  short *psVar8;
  short sVar9;
  longlong lVar10;
  int iVar11;
  longlong lVar12;
  undefined1 auStackY_d8 [32];
  WCHAR local_a8 [64];
  ulonglong local_28;
  
  local_28 = DAT_140071348 ^ (ulonglong)auStackY_d8;
  p_Var7 = FUN_140040054();
  p_Var1 = p_Var7 + 0x98;
  iVar4 = FUN_140041b30((ushort *)param_1,
                        (-(uint)(*(int *)(p_Var7 + 0xb4) != 0) & 0xfffff005) + 0x1002,local_a8,0x40)
  ;
  iVar11 = 0;
  if (iVar4 == 0) {
LAB_14004b8f6:
    *(undefined4 *)(p_Var7 + 0xa8) = 0;
    uVar6 = 1;
  }
  else {
    iVar4 = _wcsicmp(*(wchar_t **)(p_Var7 + 0xa0),local_a8);
    lVar10 = -1;
    if (iVar4 != 0) goto LAB_14004b9e7;
    iVar4 = FUN_140041b30((ushort *)param_1,
                          (-(uint)(*(int *)(p_Var7 + 0xb0) != 0) & 0xfffff002) + 0x1001,local_a8,
                          0x40);
    if (iVar4 == 0) goto LAB_14004b8f6;
    iVar4 = _wcsicmp(*(wchar_t **)p_Var1,local_a8);
    if (iVar4 == 0) {
      lVar12 = -1;
      *(uint *)(p_Var7 + 0xa8) = *(uint *)(p_Var7 + 0xa8) | 0x304;
      do {
        lVar12 = lVar12 + 1;
      } while (param_1[lVar12] != L'\0');
LAB_14004b9ca:
      uVar5 = FUN_140049c3c((short *)(p_Var7 + 0x2f0),0x55,(longlong)param_1,lVar12 + 1);
      if (uVar5 != 0) goto LAB_14004bb5e;
    }
    else if ((*(uint *)(p_Var7 + 0xa8) & 2) == 0) {
      if ((*(int *)(p_Var7 + 0xac) == 0) ||
         (iVar4 = _wcsnicmp(*(wchar_t **)p_Var1,local_a8,(longlong)*(int *)(p_Var7 + 0xac)),
         iVar4 != 0)) {
        if ((((byte)p_Var7[0xa8] & 1) != 0) ||
           (bVar3 = FUN_14004bd1c(param_1), (int)CONCAT71(extraout_var,bVar3) == 0))
        goto LAB_14004b9e7;
        *(uint *)(p_Var7 + 0xa8) = *(uint *)(p_Var7 + 0xa8) | 1;
        lVar12 = -1;
        do {
          lVar12 = lVar12 + 1;
        } while (param_1[lVar12] != L'\0');
      }
      else {
        *(uint *)(p_Var7 + 0xa8) = *(uint *)(p_Var7 + 0xa8) | 2;
        lVar12 = -1;
        do {
          lVar12 = lVar12 + 1;
        } while (param_1[lVar12] != L'\0');
      }
      goto LAB_14004b9ca;
    }
LAB_14004b9e7:
    if ((*(uint *)(p_Var7 + 0xa8) & 0x300) != 0x300) {
      iVar4 = FUN_140041b30((ushort *)param_1,
                            (-(uint)(*(int *)(p_Var7 + 0xb0) != 0) & 0xfffff002) + 0x1001,local_a8,
                            0x40);
      if (iVar4 == 0) goto LAB_14004b8f6;
      iVar4 = _wcsicmp(*(wchar_t **)p_Var1,local_a8);
      if (iVar4 == 0) {
        uVar6 = *(uint *)(p_Var7 + 0xa8);
        *(uint *)(p_Var7 + 0xa8) = uVar6 | 0x200;
        if (*(int *)(p_Var7 + 0xb0) == 0) {
          if (*(int *)(p_Var7 + 0xac) != 0) {
            lVar12 = -1;
            do {
              lVar12 = lVar12 + 1;
            } while (*(short *)(*(longlong *)p_Var1 + lVar12 * 2) != 0);
            if ((int)lVar12 == *(int *)(p_Var7 + 0xac)) {
              bVar3 = FUN_14004bd1c(param_1);
              if ((int)CONCAT71(extraout_var_00,bVar3) == 0) {
                psVar2 = *(short **)p_Var1;
                if (psVar2 != (short *)0x0) {
                  sVar9 = *psVar2;
                  psVar8 = psVar2;
                  iVar11 = 0;
                  while ((psVar8 = psVar8 + 1, (ushort)(sVar9 - 0x41U) < 0x1a ||
                         ((ushort)(sVar9 - 0x61U) < 0x1a))) {
                    iVar11 = iVar11 + 1;
                    sVar9 = *psVar8;
                  }
                }
                lVar12 = -1;
                do {
                  lVar12 = lVar12 + 1;
                } while (psVar2[lVar12] != 0);
                if (iVar11 == (int)lVar12) goto LAB_14004bb0d;
              }
              *(uint *)(p_Var7 + 0xa8) = *(uint *)(p_Var7 + 0xa8) | 0x100;
              if (*(short *)(p_Var7 + 0x2f0) == 0) {
                do {
                  lVar10 = lVar10 + 1;
                } while (param_1[lVar10] != L'\0');
                goto LAB_14004bafa;
              }
              goto LAB_14004bb0d;
            }
          }
          *(uint *)(p_Var7 + 0xa8) = uVar6 | 0x300;
          if (*(short *)(p_Var7 + 0x2f0) == 0) {
            do {
              lVar10 = lVar10 + 1;
            } while (param_1[lVar10] != L'\0');
            goto LAB_14004bafa;
          }
        }
        else {
          *(uint *)(p_Var7 + 0xa8) = uVar6 | 0x300;
          if (*(short *)(p_Var7 + 0x2f0) == 0) {
            do {
              lVar10 = lVar10 + 1;
            } while (param_1[lVar10] != L'\0');
LAB_14004bafa:
            uVar5 = FUN_140049c3c((short *)(p_Var7 + 0x2f0),0x55,(longlong)param_1,lVar10 + 1);
            if (uVar5 != 0) {
LAB_14004bb5e:
                    /* WARNING: Subroutine does not return */
              _invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
            }
          }
        }
      }
    }
LAB_14004bb0d:
    uVar6 = ~(*(uint *)(p_Var7 + 0xa8) >> 2) & 1;
  }
  return uVar6;
}

