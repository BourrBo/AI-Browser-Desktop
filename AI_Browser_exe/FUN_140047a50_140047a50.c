// FUN_140047a50 @ 140047a50

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

LPWSTR FUN_140047a50(__crt_locale_pointers *param_1,int param_2,ushort *param_3,LCTYPE param_4,
                    longlong *param_5)

{
  int iVar1;
  ulong uVar2;
  DWORD DVar3;
  LPVOID pvVar4;
  LPWSTR pWVar5;
  LPWSTR pWVar6;
  undefined1 auStackY_108 [32];
  undefined4 local_d8 [4];
  undefined1 local_c8 [128];
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStackY_108;
  pWVar6 = (LPWSTR)0x0;
  *param_5 = 0;
  if (param_2 == 1) {
    iVar1 = FUN_1400478d4(param_1,param_3,param_4,(ulonglong)local_c8,0x80);
    if (iVar1 != 0) {
      pvVar4 = _calloc_base((longlong)iVar1,1);
      *param_5 = (longlong)pvVar4;
      FUN_1400403b4((LPVOID)0x0);
      if (*param_5 == 0) {
        return (LPWSTR)0xffffffff;
      }
      uVar2 = FUN_1400463c0((char *)*param_5,(longlong)iVar1,(longlong)local_c8,
                            (longlong)(iVar1 + -1));
      if (uVar2 == 0) {
        return (LPWSTR)0x0;
      }
                    /* WARNING: Subroutine does not return */
      _invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
    }
    DVar3 = GetLastError();
    if (DVar3 != 0x7a) {
      return (LPWSTR)0xffffffff;
    }
    iVar1 = FUN_1400478d4(param_1,param_3,param_4,0,0);
    if (iVar1 == 0) {
      return (LPWSTR)0xffffffff;
    }
    pWVar5 = _calloc_base((longlong)iVar1,1);
    if (pWVar5 != (LPWSTR)0x0) {
      iVar1 = FUN_1400478d4(param_1,param_3,param_4,(ulonglong)pWVar5,iVar1);
LAB_140047b4f:
      if (iVar1 != 0) {
        *param_5 = (longlong)pWVar5;
        pWVar5 = pWVar6;
        goto LAB_140047b61;
      }
    }
  }
  else {
    if (param_2 != 2) {
      if (param_2 != 0) {
        return (LPWSTR)0xffffffff;
      }
      local_d8[0] = 0;
      iVar1 = FUN_140041b30(param_3,param_4 | 0x20000000,(LPWSTR)local_d8,2);
      if (iVar1 == 0) {
        return (LPWSTR)0xffffffff;
      }
      *(undefined1 *)param_5 = (undefined1)local_d8[0];
      return (LPWSTR)0x0;
    }
    iVar1 = FUN_140041b30(param_3,param_4,(LPWSTR)0x0,0);
    if (iVar1 == 0) {
      return (LPWSTR)0xffffffff;
    }
    pWVar5 = _calloc_base((longlong)iVar1,2);
    if (pWVar5 != (LPWSTR)0x0) {
      iVar1 = FUN_140041b30(param_3,param_4,pWVar5,iVar1);
      goto LAB_140047b4f;
    }
  }
  pWVar6 = (LPWSTR)0xffffffff;
LAB_140047b61:
  FUN_1400403b4(pWVar5);
  return pWVar6;
}

