// FUN_14003e870 @ 14003e870

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

void FUN_14003e870(longlong param_1,undefined8 param_2,wchar_t *param_3)

{
  short sVar1;
  short sVar2;
  int iVar3;
  ulong uVar4;
  wchar_t *pwVar5;
  size_t sVar6;
  longlong lVar7;
  longlong extraout_RAX;
  __acrt_ptd *p_Var8;
  ulonglong uVar9;
  size_t sVar10;
  ulonglong uVar11;
  ulonglong uVar12;
  ulonglong uVar13;
  ulonglong uVar14;
  uint uVar15;
  longlong *plVar16;
  undefined **ppuVar17;
  undefined1 auStackY_248 [32];
  undefined4 local_218 [4];
  __acrt_ptd local_208 [272];
  short local_f8 [88];
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStackY_248;
  uVar13 = 0;
  if ((int)param_2 != 0) {
    if (param_3 == (wchar_t *)0x0) {
      return;
    }
    FUN_14003eb00(param_1,param_2,param_3);
    return;
  }
  if (param_3 != (wchar_t *)0x0) {
    if (((*param_3 == L'L') && (param_3[1] == L'C')) && (param_3[2] == L'_')) {
      do {
        pwVar5 = wcspbrk(param_3,L"=;");
        if (pwVar5 == (wchar_t *)0x0) {
          return;
        }
        sVar10 = (longlong)pwVar5 - (longlong)param_3 >> 1;
        if (sVar10 == 0) {
          return;
        }
        if (*pwVar5 == L';') {
          return;
        }
        uVar15 = 1;
        ppuVar17 = &PTR_u_LC_COLLATE_14005dd88;
        do {
          iVar3 = wcsncmp((wchar_t *)*ppuVar17,param_3,sVar10);
          if (iVar3 == 0) {
            sVar6 = 0xffffffffffffffff;
            do {
              sVar6 = sVar6 + 1;
            } while (*(short *)(*ppuVar17 + sVar6 * 2) != 0);
            if (sVar10 == sVar6) break;
          }
          uVar15 = uVar15 + 1;
          ppuVar17 = ppuVar17 + 3;
        } while ((longlong)ppuVar17 < 0x14005dde9);
        pwVar5 = pwVar5 + 1;
        sVar10 = wcscspn(pwVar5,L";");
        if ((sVar10 == 0) && (*pwVar5 != L';')) {
          return;
        }
        if ((int)uVar15 < 6) {
          uVar4 = FUN_140049c3c((short *)local_208,0x83,(longlong)pwVar5,sVar10);
          if (uVar4 != 0) {
                    /* WARNING: Subroutine does not return */
            _invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
          }
          if (0x105 < sVar10 * 2) {
                    /* WARNING: Subroutine does not return */
            FUN_140026aa8();
          }
          *(undefined2 *)(local_208 + sVar10 * 2) = 0;
          lVar7 = FUN_14003eb00(param_1,(ulonglong)uVar15,(wchar_t *)local_208);
          if (lVar7 != 0) {
            uVar13 = (ulonglong)((int)uVar13 + 1);
          }
        }
        iVar3 = (int)uVar13;
      } while ((pwVar5[sVar10] != L'\0') && (param_3 = pwVar5 + sVar10 + 1, *param_3 != L'\0'));
    }
    else {
      FUN_14003e0f8(param_3,local_208,0x83,local_f8,0x55,local_218);
      if (extraout_RAX == 0) {
        return;
      }
      plVar16 = (longlong *)(param_1 + 0x28);
      uVar9 = uVar13;
      uVar11 = 1;
      uVar14 = uVar13;
      do {
        uVar12 = uVar11;
        if ((int)uVar9 != 0) {
          p_Var8 = local_208;
          lVar7 = *plVar16 - (longlong)p_Var8;
          do {
            sVar1 = *(short *)p_Var8;
            sVar2 = *(short *)(p_Var8 + lVar7);
            if (sVar1 != sVar2) break;
            p_Var8 = p_Var8 + 2;
          } while (sVar2 != 0);
          if ((sVar1 == sVar2) ||
             (lVar7 = FUN_14003eb00(param_1,uVar9,(wchar_t *)local_208), uVar12 = uVar13, lVar7 != 0
             )) {
            uVar14 = (ulonglong)((int)uVar14 + 1);
            uVar12 = uVar11;
          }
        }
        iVar3 = (int)uVar14;
        uVar15 = (int)uVar9 + 1;
        uVar9 = (ulonglong)uVar15;
        plVar16 = plVar16 + 4;
        uVar11 = uVar12;
      } while ((int)uVar15 < 6);
      if ((int)uVar12 != 0) goto LAB_14003ea13;
    }
    if (iVar3 == 0) {
      return;
    }
  }
LAB_14003ea13:
  FUN_14003e684(param_1);
  return;
}

