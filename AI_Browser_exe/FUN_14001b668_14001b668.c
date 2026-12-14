// FUN_14001b668 @ 14001b668

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

void FUN_14001b668(LPCWSTR param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4)

{
  bool bVar1;
  int iVar2;
  undefined1 (*pauVar3) [32];
  undefined8 *puVar4;
  int *piVar5;
  undefined *puVar6;
  HMODULE pHVar7;
  LPCWSTR pWVar8;
  undefined8 *puVar9;
  undefined1 auStackY_308 [32];
  longlong local_2c8 [17];
  undefined **local_240 [12];
  undefined8 local_1e0 [3];
  longlong local_1c8 [17];
  undefined **local_140 [12];
  HINSTANCE__ local_e0 [8];
  HMODULE local_c0;
  WCHAR local_b8 [20];
  undefined8 local_90;
  basic_string<char,std::char_traits<char>,std::allocator<char>_> local_88 [32];
  undefined8 local_68 [8];
  ulonglong local_28;
  
  local_28 = DAT_140071348 ^ (ulonglong)auStackY_308;
  pauVar3 = FUN_14001a564(param_1);
  puVar4 = (undefined8 *)FUN_14001b9e4(&PTR_FUN_1400710a0,(longlong)pauVar3,(int *)0x0,param_4);
  piVar5 = (int *)FUN_14001c8bc();
  bVar1 = FUN_14001c930(piVar5,0);
  if (bVar1) {
    FUN_140002e14(local_2c8,1);
    FUN_1400012f0(local_2c8,"JVM library: \"");
    pWVar8 = param_1;
    if (7 < *(ulonglong *)(param_1 + 0xc)) {
      pWVar8 = *(LPCWSTR *)param_1;
    }
    FUN_14000230c(local_2c8,pWVar8,*(ulonglong *)(param_1 + 8));
    FUN_1400012f0(local_2c8,"\"");
    puVar6 = FUN_14001c8bc();
    param_4 = 0xc9;
    FUN_140006fb4((longlong)puVar6,0,
                  (undefined1 (*) [32])
                  L"s\\open\\src\\jdk.jpackage\\share\\native\\applauncher\\JvmLauncher.cpp",0xc9,
                  (undefined1 (*) [32])L"Jvm::launch",(longlong)local_2c8);
    FUN_140003a14((longlong)local_240);
    local_240[0] = std::ios_base::vftable;
    std::ios_base::_Ios_base_dtor((ios_base *)local_240);
  }
  pWVar8 = param_1 + 8;
  FUN_14001746c(local_1c8,"JLI_Launch");
  FUN_140002e14(local_2c8,1);
  if (7 < *(ulonglong *)(param_1 + 0xc)) {
    param_1 = *(LPCWSTR *)param_1;
  }
  FUN_14000230c(local_2c8,param_1,*(ulonglong *)pWVar8);
  pHVar7 = FUN_14001e200(local_e0,(longlong)local_2c8);
  FUN_14001e080(local_b8,(undefined8 *)pHVar7);
  FUN_1400077c4((longlong)local_1c8,local_88);
  puVar9 = &local_90;
  FUN_1400199ec((undefined8 *)local_b8,(longlong)local_1c8,puVar9);
  if (local_c0 != (HMODULE)0x0) {
    FUN_14001e578(local_c0);
  }
  FID_conflict__Tidy_deallocate((longlong *)local_e0);
  FUN_140003a14((longlong)local_240);
  local_240[0] = std::ios_base::vftable;
  std::ios_base::_Ios_base_dtor((ios_base *)local_240);
  FUN_140003a14((longlong)local_140);
  local_140[0] = std::ios_base::vftable;
  std::ios_base::_Ios_base_dtor((ios_base *)local_140);
  puVar6 = (undefined *)FUN_14001a1fc((longlong)local_b8);
  iVar2 = FUN_14001bb20(puVar4,puVar6,puVar9,param_4);
  if (iVar2 != 0) {
    puVar4 = FUN_1400032c0(local_1e0,
                           "s\\open\\src\\jdk.jpackage\\share\\native\\applauncher\\JvmLauncher.cpp"
                           ,"Jvm::launch",0xd0);
    FUN_1400193d4(local_68,"Failed to launch JVM",puVar4);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_68,(ThrowInfo *)&DAT_14006f4c0);
  }
  FUN_140019b98((longlong *)local_b8);
  if (puVar4 != (undefined8 *)0x0) {
    FUN_14002d0c8(puVar4);
  }
  return;
}

