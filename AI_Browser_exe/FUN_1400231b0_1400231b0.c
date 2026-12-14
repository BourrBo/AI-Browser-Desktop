// FUN_1400231b0 @ 1400231b0

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined8 * FUN_1400231b0(undefined8 *param_1,HMODULE param_2)

{
  DWORD DVar1;
  HMODULE pHVar2;
  undefined8 *puVar3;
  LPWSTR pWVar4;
  ulonglong uVar5;
  undefined1 auStackY_1e8 [32];
  LPWSTR local_1b0;
  longlong lStack_1a8;
  longlong local_1a0;
  undefined8 *local_190;
  HINSTANCE__ local_188 [6];
  undefined8 local_170 [3];
  longlong local_158 [30];
  undefined8 local_68 [8];
  ulonglong local_28;
  
  local_28 = DAT_140071348 ^ (ulonglong)auStackY_1e8;
  local_1b0 = (LPWSTR)0x0;
  lStack_1a8 = 0;
  local_1a0 = 0;
  local_190 = param_1;
  FUN_14001ce1c(&local_1b0,0x104);
  while( true ) {
    DVar1 = GetModuleFileNameW(param_2,local_1b0,(DWORD)(lStack_1a8 - (longlong)local_1b0 >> 1));
    uVar5 = lStack_1a8 - (longlong)local_1b0 >> 1;
    if (DVar1 < uVar5) break;
    FUN_14001cebc((longlong *)&local_1b0,uVar5 * 2);
  }
  if (DVar1 != 0) {
    *param_1 = 0;
    param_1[1] = 0;
    param_1[2] = 0;
    param_1[3] = 0;
    if (local_1b0 == local_1b0 + DVar1) {
      param_1[2] = 0;
      param_1[3] = 7;
      *(undefined2 *)param_1 = 0;
    }
    else {
      FUN_140001934(param_1,(undefined8 *)local_1b0,
                    (longlong)(local_1b0 + DVar1) - (longlong)local_1b0 >> 1);
    }
    if (local_1b0 != (LPWSTR)0x0) {
      pWVar4 = local_1b0;
      if ((0xfff < (ulonglong)((local_1a0 - (longlong)local_1b0 >> 1) * 2)) &&
         (pWVar4 = *(LPWSTR *)(local_1b0 + -4),
         0x1f < (ulonglong)((longlong)local_1b0 + (-8 - (longlong)pWVar4)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pWVar4);
    }
    return param_1;
  }
  FUN_14001746c(local_158,"GetModuleFileName failed");
  DVar1 = GetLastError();
  pHVar2 = FUN_14001e7d8(local_188,(longlong)local_158,(LPCWSTR)GetModuleFileNameW_exref,DVar1,
                         "System error");
  puVar3 = FUN_1400032c0(local_170,
                         "s\\open\\src\\jdk.jpackage\\windows\\native\\common\\WinSysInfo.cpp",
                         "SysInfo::`anonymous-namespace\'::getModulePath",0x5c);
  FUN_1400171f0(local_68,(longlong *)pHVar2,puVar3);
                    /* WARNING: Subroutine does not return */
  _CxxThrowException(local_68,(ThrowInfo *)&DAT_14006f5a8);
}

