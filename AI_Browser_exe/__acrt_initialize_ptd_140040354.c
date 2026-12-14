// __acrt_initialize_ptd @ 140040354

/* Library Function - Single Match
    __acrt_initialize_ptd
   
   Libraries: Visual Studio 2015 Release, Visual Studio 2017 Release, Visual Studio 2019 Release */

ulonglong __acrt_initialize_ptd(void)

{
  undefined4 uVar1;
  ulonglong uVar2;
  __acrt_ptd *p_Var3;
  undefined4 extraout_var_00;
  undefined4 extraout_var;
  
  DAT_140071590 = FlsAlloc(FUN_14003fed4);
  uVar2 = CONCAT44(extraout_var,DAT_140071590);
  if (DAT_140071590 != 0xffffffff) {
    p_Var3 = FUN_1400401cc();
    if (p_Var3 != (__acrt_ptd *)0x0) {
      return CONCAT71((int7)((ulonglong)p_Var3 >> 8),1);
    }
    uVar1 = __acrt_uninitialize_ptd();
    uVar2 = CONCAT44(extraout_var_00,uVar1);
  }
  return uVar2 & 0xffffffffffffff00;
}

