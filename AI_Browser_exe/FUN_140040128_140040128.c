// FUN_140040128 @ 140040128

__acrt_ptd * FUN_140040128(void)

{
  BOOL BVar1;
  __acrt_ptd *p_Var2;
  
  if ((DAT_140071590 == 0xffffffff) ||
     (p_Var2 = FlsGetValue(DAT_140071590), p_Var2 == (__acrt_ptd *)0x0)) {
    BVar1 = FlsSetValue(DAT_140071590,(PVOID)0xffffffffffffffff);
    if (BVar1 != 0) {
      p_Var2 = _calloc_base(1,0x3c8);
      if (p_Var2 == (__acrt_ptd *)0x0) {
        FlsSetValue(DAT_140071590,(PVOID)0x0);
        p_Var2 = (__acrt_ptd *)0x0;
      }
      else {
        BVar1 = FlsSetValue(DAT_140071590,p_Var2);
        if (BVar1 != 0) {
          construct_ptd_array(p_Var2);
          FUN_1400403b4((LPVOID)0x0);
          return p_Var2;
        }
        FlsSetValue(DAT_140071590,(PVOID)0x0);
      }
      FUN_1400403b4(p_Var2);
    }
  }
  else if (p_Var2 != (__acrt_ptd *)0xffffffffffffffff) {
    return p_Var2;
  }
                    /* WARNING: Subroutine does not return */
  FUN_14003c6dc();
}

