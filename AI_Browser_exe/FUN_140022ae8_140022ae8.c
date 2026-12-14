// FUN_140022ae8 @ 140022ae8

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

longlong * FUN_140022ae8(longlong *param_1,int param_2)

{
  undefined1 (*pauVar1) [32];
  DWORD DVar2;
  LPWSTR lpCmdLine;
  LPWSTR *hMem;
  ulonglong uVar3;
  HMODULE pHVar4;
  undefined8 *puVar5;
  LPVOID pvVar6;
  uint uVar7;
  ulonglong uVar8;
  LPWSTR *ppWVar9;
  undefined1 auStackY_1d8 [32];
  int local_1a8 [2];
  longlong *local_1a0;
  HINSTANCE__ local_198 [6];
  longlong local_180 [29];
  LPVOID local_98;
  undefined8 uStack_90;
  undefined8 local_88;
  ulonglong local_80;
  undefined8 local_78 [8];
  ulonglong local_38;
  
  local_38 = DAT_140071348 ^ (ulonglong)auStackY_1d8;
  local_1a8[0] = 0;
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  local_1a8[1] = 1;
  local_1a0 = param_1;
  lpCmdLine = GetCommandLineW();
  hMem = CommandLineToArgvW(lpCmdLine,local_1a8);
  if (hMem == (LPWSTR *)0x0) {
    FUN_14001746c(local_180,"CommandLineToArgvW failed");
    DVar2 = GetLastError();
    pHVar4 = FUN_14001e7d8(local_198,(longlong)local_180,(LPCWSTR)CommandLineToArgvW_exref,DVar2,
                           "System error");
    puVar5 = FUN_1400032c0(&local_98,
                           "s\\open\\src\\jdk.jpackage\\windows\\native\\common\\WinSysInfo.cpp",
                           "SysInfo::getCommandArgs",0x8b);
    FUN_1400171f0(local_78,(longlong *)pHVar4,puVar5);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_78,(ThrowInfo *)&DAT_14006f5a8);
  }
  uVar8 = (ulonglong)(param_2 == 1);
  if ((int)(uint)(param_2 == 1) < local_1a8[0]) {
    ppWVar9 = hMem + uVar8;
    do {
      pauVar1 = (undefined1 (*) [32])*ppWVar9;
      local_98 = (LPVOID)0x0;
      uStack_90 = 0;
      local_88 = 0;
      local_80 = 0;
      uVar3 = FUN_14002d22c(pauVar1);
      FUN_140001934(&local_98,(undefined8 *)pauVar1,uVar3);
      FUN_14001f044(param_1,&local_98);
      if (7 < local_80) {
        pvVar6 = local_98;
        if ((0xfff < local_80 * 2 + 2) &&
           (pvVar6 = *(LPVOID *)((longlong)local_98 + -8),
           0x1f < (ulonglong)((longlong)local_98 + (-8 - (longlong)pvVar6)))) {
                    /* WARNING: Subroutine does not return */
          FUN_14002d050();
        }
        thunk_FUN_14002d0c8(pvVar6);
      }
      uVar7 = (int)uVar8 + 1;
      uVar8 = (ulonglong)uVar7;
      ppWVar9 = ppWVar9 + 1;
    } while ((int)uVar7 < local_1a8[0]);
  }
  LocalFree(hMem);
  return param_1;
}

