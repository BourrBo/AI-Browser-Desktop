// FUN_14002193c @ 14002193c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

HMODULE FUN_14002193c(HMODULE param_1,LPCWSTR param_2)

{
  bool bVar1;
  DWORD DVar2;
  ulonglong uVar3;
  int *piVar4;
  undefined8 *puVar5;
  code *pcVar6;
  longlong lVar7;
  undefined *puVar8;
  HMODULE pHVar9;
  HMODULE pHVar10;
  longlong *plVar11;
  LPVOID pvVar12;
  undefined8 ****ppppuVar13;
  LPCWSTR pWVar14;
  bool bVar15;
  undefined1 auStackY_4d8 [32];
  HMODULE local_490;
  HMODULE *local_488;
  undefined1 local_480;
  HMODULE local_470;
  longlong local_468 [17];
  undefined **local_3e0 [12];
  longlong local_380 [17];
  undefined **local_2f8 [12];
  longlong local_298 [17];
  undefined **local_210 [12];
  undefined8 ***local_1b0 [2];
  ulonglong local_1a0;
  ulonglong local_198;
  LPVOID local_190;
  undefined8 uStack_188;
  undefined8 local_180;
  ulonglong uStack_178;
  longlong local_170 [4];
  HMODULE local_150;
  WCHAR local_148 [20];
  undefined8 local_120;
  basic_string<char,std::char_traits<char>,std::allocator<char>_> local_118 [32];
  undefined8 local_f8 [8];
  longlong local_b8 [16];
  ulonglong local_38;
  
  local_38 = DAT_140071348 ^ (ulonglong)auStackY_4d8;
  pHVar10 = (HMODULE)0x0;
  bVar15 = false;
  local_190 = (LPVOID)0x0;
  uStack_188 = 0;
  local_180 = 0;
  uStack_178 = 0;
  local_490 = param_1;
  uVar3 = FUN_14002d22c((undefined1 (*) [32])L"`anonymous-namespace\'::loadDllWithAddDllDirectory");
  FUN_140001934(&local_190,(undefined8 *)L"`anonymous-namespace\'::loadDllWithAddDllDirectory",uVar3
               );
  piVar4 = (int *)FUN_14001c8bc();
  FUN_14001bf5c(local_b8,piVar4,0,
                (undefined1 (*) [32])
                L"s\\open\\src\\jdk.jpackage\\windows\\native\\applauncher\\WinLauncher.cpp",0x4a,
                (undefined1 (*) [32])L"`anonymous-namespace\'::loadDllWithAddDllDirectory",
                &local_190);
  if (7 < uStack_178) {
    pvVar12 = local_190;
    if ((0xfff < uStack_178 * 2 + 2) &&
       (pvVar12 = *(LPVOID *)((longlong)local_190 + -8),
       0x1f < (ulonglong)((longlong)local_190 + (-8 - (longlong)pvVar12)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar12);
  }
  local_180 = _DAT_140055c10;
  uStack_178 = _UNK_140055c18;
  local_190 = (LPVOID)((ulonglong)local_190 & 0xffffffffffff0000);
  FUN_140018e8c(local_1b0,(ushort *)param_2);
  FUN_14001746c(local_380,"AddDllDirectory");
  FUN_14001746c(local_298,"kernel32.dll");
  puVar5 = FUN_14001e344(local_170,(longlong)local_298);
  FUN_14001e080(local_148,puVar5);
  FUN_1400077c4((longlong)local_380,local_118);
  FUN_1400199ec((undefined8 *)local_148,(longlong)local_380,&local_120);
  if (local_150 != (HMODULE)0x0) {
    FUN_14001e578(local_150);
  }
  FID_conflict__Tidy_deallocate(local_170);
  FUN_140003a14((longlong)local_210);
  local_210[0] = std::ios_base::vftable;
  std::ios_base::_Ios_base_dtor((ios_base *)local_210);
  FUN_140003a14((longlong)local_2f8);
  local_2f8[0] = std::ios_base::vftable;
  std::ios_base::_Ios_base_dtor((ios_base *)local_2f8);
  pcVar6 = (code *)FUN_14001fe68((longlong)local_148);
  ppppuVar13 = local_1b0;
  if (7 < local_198) {
    ppppuVar13 = (undefined8 ****)local_1b0[0];
  }
  lVar7 = (*pcVar6)(ppppuVar13);
  if (lVar7 == 0) {
    plVar11 = FUN_1400034a4(local_468);
    DVar2 = GetLastError();
    plVar11 = FUN_1400015f4(plVar11,"AddDllDirectory(");
    plVar11 = FUN_140003ec4(plVar11,local_1b0);
    plVar11 = FUN_1400015f4(plVar11,") failed");
    pHVar10 = FUN_14001e7d8((HMODULE)&local_488,(longlong)plVar11,(LPCWSTR)pcVar6,DVar2,
                            "System error");
    puVar5 = FUN_1400032c0(&local_190,
                           "s\\open\\src\\jdk.jpackage\\windows\\native\\applauncher\\WinLauncher.cpp"
                           ,"`anonymous-namespace\'::loadDllWithAddDllDirectory",0x57);
    FUN_1400171f0(local_f8,(longlong *)pHVar10,puVar5);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_f8,(ThrowInfo *)&DAT_14006f5a8);
  }
  piVar4 = (int *)FUN_14001c8bc();
  bVar1 = FUN_14001c930(piVar4,0);
  if (bVar1) {
    FUN_140002e14(local_468,1);
    FUN_1400012f0(local_468,"AddDllDirectory(");
    ppppuVar13 = local_1b0;
    if (7 < local_198) {
      ppppuVar13 = (undefined8 ****)local_1b0[0];
    }
    FUN_14000230c(local_468,ppppuVar13,local_1a0);
    FUN_1400012f0(local_468,"): OK");
    puVar8 = FUN_14001c8bc();
    FUN_140006fb4((longlong)puVar8,0,
                  (undefined1 (*) [32])
                  L"s\\open\\src\\jdk.jpackage\\windows\\native\\applauncher\\WinLauncher.cpp",0x5a,
                  (undefined1 (*) [32])L"`anonymous-namespace\'::loadDllWithAddDllDirectory",
                  (longlong)local_468);
    FUN_140003a14((longlong)local_3e0);
    local_3e0[0] = std::ios_base::vftable;
    std::ios_base::_Ios_base_dtor((ios_base *)local_3e0);
  }
  pWVar14 = param_2;
  if (7 < *(ulonglong *)(param_2 + 0xc)) {
    pWVar14 = *(LPCWSTR *)param_2;
  }
  local_490 = LoadLibraryExW(pWVar14,(HANDLE)0x0,0x1000);
  piVar4 = (int *)FUN_14001c8bc();
  bVar1 = FUN_14001c930(piVar4,0);
  if (bVar1) {
    FUN_140002e14(local_468,1);
    FUN_1400012f0(local_468,"LoadLibraryEx(");
    pWVar14 = param_2;
    if (7 < *(ulonglong *)(param_2 + 0xc)) {
      pWVar14 = *(LPCWSTR *)param_2;
    }
    FUN_14000230c(local_468,pWVar14,*(ulonglong *)(param_2 + 8));
    FUN_1400012f0(local_468,", LOAD_LIBRARY_SEARCH_DEFAULT_DIRS): ");
    FUN_140019e84(local_468,local_490);
    puVar8 = FUN_14001c8bc();
    FUN_140006fb4((longlong)puVar8,0,
                  (undefined1 (*) [32])
                  L"s\\open\\src\\jdk.jpackage\\windows\\native\\applauncher\\WinLauncher.cpp",0x62,
                  (undefined1 (*) [32])L"`anonymous-namespace\'::loadDllWithAddDllDirectory",
                  (longlong)local_468);
    FUN_140003a14((longlong)local_3e0);
    local_3e0[0] = std::ios_base::vftable;
    std::ios_base::_Ios_base_dtor((ios_base *)local_3e0);
  }
  pWVar14 = param_2 + 8;
  local_488 = &local_490;
  local_480 = 0;
  pHVar9 = (HMODULE)FUN_140026798(0x28);
  local_470 = pHVar9;
  if (pHVar9 != (HMODULE)0x0) {
    FUN_140002e14(local_380,1);
    if (7 < *(ulonglong *)(param_2 + 0xc)) {
      param_2 = *(LPCWSTR *)param_2;
    }
    FUN_14000230c(local_380,param_2,*(ulonglong *)pWVar14);
    bVar15 = true;
    pHVar10 = FUN_14001e200(pHVar9,(longlong)local_380);
  }
  *(HMODULE *)param_1 = pHVar10;
  if (bVar15) {
    FUN_140003a14((longlong)local_2f8);
    local_2f8[0] = std::ios_base::vftable;
    std::ios_base::_Ios_base_dtor((ios_base *)local_2f8);
  }
  FUN_14001fc3c(&local_488);
  FUN_140019b98((longlong *)local_148);
  FID_conflict__Tidy_deallocate((longlong *)local_1b0);
  FUN_14001c138(local_b8);
  return param_1;
}

