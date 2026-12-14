// FUN_14001e080 @ 14001e080

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

LPCWSTR FUN_14001e080(LPCWSTR param_1,undefined8 *param_2)

{
  LPCWSTR pWVar1;
  BOOL BVar2;
  DWORD DVar3;
  longlong *plVar4;
  HMODULE pHVar5;
  undefined8 *puVar6;
  LPCWSTR lpModuleName;
  undefined1 auStackY_1b8 [32];
  HMODULE local_188;
  LPCWSTR local_180;
  WCHAR local_178 [4];
  HINSTANCE__ local_170 [6];
  undefined8 local_158 [3];
  longlong local_140 [29];
  undefined8 local_58 [8];
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStackY_1b8;
  param_1[0] = L'\0';
  param_1[1] = L'\0';
  param_1[2] = L'\0';
  param_1[3] = L'\0';
  param_1[4] = L'\0';
  param_1[5] = L'\0';
  param_1[6] = L'\0';
  param_1[7] = L'\0';
  param_1[8] = L'\0';
  param_1[9] = L'\0';
  param_1[10] = L'\0';
  param_1[0xb] = L'\0';
  param_1[0xc] = L'\0';
  param_1[0xd] = L'\0';
  param_1[0xe] = L'\0';
  param_1[0xf] = L'\0';
  puVar6 = param_2;
  if (7 < (ulonglong)param_2[3]) {
    puVar6 = (undefined8 *)*param_2;
  }
  local_180 = param_1;
  FUN_140001b00((undefined8 *)param_1,puVar6,param_2[2]);
  pWVar1 = param_1 + 0x10;
  pWVar1[0] = L'\0';
  pWVar1[1] = L'\0';
  pWVar1[2] = L'\0';
  pWVar1[3] = L'\0';
  local_188 = (HMODULE)0x0;
  lpModuleName = param_1;
  if (7 < *(ulonglong *)(param_1 + 0xc)) {
    lpModuleName = *(LPCWSTR *)param_1;
  }
  BVar2 = GetModuleHandleExW(0,lpModuleName,&local_188);
  if (BVar2 == 0) {
    plVar4 = FUN_1400034a4(local_140);
    DVar3 = GetLastError();
    plVar4 = FUN_1400015f4(plVar4,"GetModuleHandleExW(");
    plVar4 = FUN_140003ec4(plVar4,(undefined8 *)param_1);
    plVar4 = FUN_1400015f4(plVar4,") failed");
    pHVar5 = FUN_14001e7d8(local_170,(longlong)plVar4,(LPCWSTR)GetModuleHandleExW_exref,DVar3,
                           "System error");
    puVar6 = FUN_1400032c0(local_158,
                           "s\\open\\src\\jdk.jpackage\\windows\\native\\common\\WinDll.cpp",
                           "Dll::Dll",0x3d);
    FUN_1400171f0(local_58,(longlong *)pHVar5,puVar6);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_58,(ThrowInfo *)&DAT_14006f5a8);
  }
  pHVar5 = local_188;
  if (pWVar1 != local_178) {
    pHVar5 = *(HMODULE *)pWVar1;
    *(HMODULE *)pWVar1 = local_188;
  }
  if (pHVar5 != (HMODULE)0x0) {
    FreeLibrary(pHVar5);
  }
  return param_1;
}

