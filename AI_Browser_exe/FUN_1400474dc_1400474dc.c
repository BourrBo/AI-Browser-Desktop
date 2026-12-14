// FUN_1400474dc @ 1400474dc

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

ulonglong FUN_1400474dc(byte *param_1,LPCWSTR param_2,ulonglong param_3,longlong *param_4)

{
  byte bVar1;
  WCHAR WVar2;
  uint uVar3;
  longlong lVar4;
  LPCWSTR pWVar5;
  int iVar6;
  DWORD DVar7;
  ulonglong uVar8;
  ulonglong uVar9;
  ulonglong uVar10;
  ulonglong uVar11;
  undefined1 auStackY_b8 [32];
  BOOL local_78 [2];
  LPCWSTR local_70;
  int local_68 [2];
  byte local_60 [8];
  ulonglong local_58;
  
  local_58 = DAT_140071348 ^ (ulonglong)auStackY_b8;
  uVar8 = 0;
  local_78[0] = 0;
  if ((param_1 != (byte *)0x0) && (param_3 == 0)) {
    return 0;
  }
  local_70 = param_2;
  if (param_2 == (LPCWSTR)0x0) {
    *(undefined1 *)(param_4 + 6) = 1;
    *(undefined4 *)((longlong)param_4 + 0x2c) = 0x16;
    FUN_14002cf64((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0,param_4);
    return 0xffffffffffffffff;
  }
  if ((char)param_4[5] == '\0') {
    FUN_140039d50(param_4);
  }
  lVar4 = param_4[3];
  uVar3 = *(uint *)(lVar4 + 0xc);
  if (uVar3 == 0xfde9) {
    local_68[0] = 0;
    local_68[1] = 0;
    uVar8 = FUN_14004feac(param_1,&local_70,param_3,local_68,(longlong)param_4);
    return uVar8;
  }
  if (param_1 == (byte *)0x0) {
    if (*(longlong *)(lVar4 + 0x138) != 0) {
      iVar6 = FUN_140046dc0(uVar3,0,local_70,-1,(LPSTR)0x0,0,(LPBOOL)0x0,local_78);
      if (((longlong)iVar6 != 0) && (local_78[0] == 0)) {
        return (longlong)iVar6 - 1;
      }
LAB_1400477f0:
      *(undefined4 *)((longlong)param_4 + 0x2c) = 0x2a;
      *(undefined1 *)(param_4 + 6) = 1;
      return 0xffffffffffffffff;
    }
    WVar2 = *local_70;
    while( true ) {
      if (WVar2 == L'\0') {
        return uVar8;
      }
      if (0xff < (ushort)WVar2) break;
      local_70 = local_70 + 1;
      uVar8 = uVar8 + 1;
      WVar2 = *local_70;
    }
  }
  else if (*(longlong *)(lVar4 + 0x138) == 0) {
    if (param_3 == 0) {
      return 0;
    }
    while ((ushort)*local_70 < 0x100) {
      param_1[uVar8] = (byte)*local_70;
      WVar2 = *local_70;
      local_70 = local_70 + 1;
      if (WVar2 == L'\0') {
        return uVar8;
      }
      uVar8 = uVar8 + 1;
      if (param_3 <= uVar8) {
        return uVar8;
      }
    }
  }
  else {
    uVar11 = param_3;
    pWVar5 = local_70;
    if (*(int *)(lVar4 + 8) != 1) {
      iVar6 = FUN_140046dc0(uVar3,0,local_70,-1,(LPSTR)param_1,(int)param_3,(LPBOOL)0x0,local_78);
      if (local_78[0] == 0) {
        if (iVar6 != 0) {
          return (longlong)iVar6 - 1;
        }
        DVar7 = GetLastError();
        if (DVar7 == 0x7a) {
          uVar11 = 0;
          if (param_3 == 0) {
            return 0;
          }
          while( true ) {
            iVar6 = *(int *)(param_4[3] + 8);
            if (5 < iVar6) {
              iVar6 = 5;
            }
            iVar6 = FUN_140046dc0(*(uint *)(param_4[3] + 0xc),0,local_70,1,(LPSTR)local_60,iVar6,
                                  (LPBOOL)0x0,local_78);
            if ((((iVar6 == 0) || (local_78[0] != 0)) || (iVar6 < 0)) ||
               (uVar10 = (ulonglong)iVar6, 5 < uVar10)) break;
            if (param_3 < uVar10 + uVar11) {
              return uVar11;
            }
            uVar9 = uVar8;
            if (0 < (longlong)uVar10) {
              do {
                bVar1 = local_60[uVar9];
                param_1[uVar11] = bVar1;
                if (bVar1 == 0) {
                  return uVar11;
                }
                uVar9 = uVar9 + 1;
                uVar11 = uVar11 + 1;
              } while ((longlong)uVar9 < (longlong)uVar10);
            }
            local_70 = local_70 + 1;
            if (param_3 <= uVar11) {
              return uVar11;
            }
          }
        }
      }
      goto LAB_1400477f0;
    }
    for (; uVar11 != 0; uVar11 = uVar11 - 1) {
      if (*pWVar5 == L'\0') {
        param_3 = ((longlong)pWVar5 - (longlong)local_70 >> 1) + 1;
        break;
      }
      pWVar5 = pWVar5 + 1;
    }
    iVar6 = FUN_140046dc0(uVar3,0,local_70,(int)param_3,(LPSTR)param_1,(int)param_3,(LPBOOL)0x0,
                          local_78);
    uVar8 = (ulonglong)iVar6;
    if ((iVar6 != 0) && (local_78[0] == 0)) {
      if (param_1[uVar8 - 1] == 0) {
        return uVar8 - 1;
      }
      return uVar8;
    }
  }
  *(undefined1 *)(param_4 + 6) = 1;
  *(undefined4 *)((longlong)param_4 + 0x2c) = 0x2a;
  return 0xffffffffffffffff;
}

