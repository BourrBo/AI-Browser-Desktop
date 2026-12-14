// __acrt_initialize_stdio @ 14003380c

/* Library Function - Single Match
    __acrt_initialize_stdio
   
   Libraries: Visual Studio 2017 Release, Visual Studio 2019 Release */

undefined8 __acrt_initialize_stdio(void)

{
  longlong lVar1;
  longlong lVar2;
  undefined4 *puVar3;
  longlong lVar4;
  undefined *puVar5;
  
  lVar1 = 0;
  lVar4 = 3;
  if (DAT_140073ac0 == 0) {
    DAT_140073ac0 = 0x200;
  }
  else if (DAT_140073ac0 < 3) {
    DAT_140073ac0 = 3;
  }
  DAT_140073ac8 = _calloc_base((longlong)DAT_140073ac0,8);
  FUN_1400403b4((LPVOID)0x0);
  if (DAT_140073ac8 == (LPVOID)0x0) {
    DAT_140073ac0 = 3;
    DAT_140073ac8 = _calloc_base(3,8);
    FUN_1400403b4((LPVOID)0x0);
    if (DAT_140073ac8 == (LPVOID)0x0) {
      return 0xffffffff;
    }
  }
  puVar3 = &DAT_1400713c8;
  puVar5 = &DAT_1400713b0;
  lVar2 = lVar1;
  do {
    FUN_140041c2c((LPCRITICAL_SECTION)(puVar5 + 0x30),4000,0);
    *(undefined **)(lVar1 + (longlong)DAT_140073ac8) = puVar5;
    if (*(longlong *)((&DAT_140074170)[lVar2 >> 6] + 0x28 + (ulonglong)((uint)lVar2 & 0x3f) * 0x48)
        + 2U < 3) {
      *puVar3 = 0xfffffffe;
    }
    lVar2 = lVar2 + 1;
    puVar5 = puVar5 + 0x58;
    lVar1 = lVar1 + 8;
    puVar3 = puVar3 + 0x16;
    lVar4 = lVar4 + -1;
  } while (lVar4 != 0);
  return 0;
}

