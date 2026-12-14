// FUN_140040294 @ 140040294

__acrt_ptd * FUN_140040294(undefined8 param_1,longlong param_2)

{
  BOOL BVar1;
  __acrt_ptd *lpFlsData;
  __acrt_ptd *p_Var2;
  
  p_Var2 = (__acrt_ptd *)0x0;
  if ((DAT_140071590 == 0xffffffff) ||
     (lpFlsData = FlsGetValue(DAT_140071590), lpFlsData == (__acrt_ptd *)0x0)) {
    BVar1 = FlsSetValue(DAT_140071590,(PVOID)0xffffffffffffffff);
    if (BVar1 == 0) {
      return (__acrt_ptd *)0x0;
    }
    lpFlsData = _calloc_base(1,0x3c8);
    if (lpFlsData == (__acrt_ptd *)0x0) {
      FlsSetValue(DAT_140071590,(PVOID)0x0);
      lpFlsData = (__acrt_ptd *)0x0;
    }
    else {
      BVar1 = FlsSetValue(DAT_140071590,lpFlsData);
      if (BVar1 != 0) {
        construct_ptd_array(lpFlsData);
        FUN_1400403b4((LPVOID)0x0);
        goto LAB_140040335;
      }
      FlsSetValue(DAT_140071590,(PVOID)0x0);
    }
    FUN_1400403b4(lpFlsData);
  }
  else {
    if (lpFlsData == (__acrt_ptd *)0xffffffffffffffff) {
      return (__acrt_ptd *)0x0;
    }
LAB_140040335:
    p_Var2 = lpFlsData + param_2 * 0x3c8;
  }
  return p_Var2;
}

