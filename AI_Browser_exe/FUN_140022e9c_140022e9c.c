// FUN_140022e9c @ 140022e9c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined8 * FUN_140022e9c(undefined8 *param_1,LPCWSTR param_2,undefined1 *param_3)

{
  DWORD DVar1;
  DWORD DVar2;
  ulonglong uVar3;
  longlong *plVar4;
  HMODULE pHVar5;
  undefined8 *puVar6;
  undefined1 (*pauVar7) [32];
  LPCWSTR pWVar8;
  undefined1 auStackY_208 [32];
  undefined1 (*local_1d0) [32];
  longlong lStack_1c8;
  longlong local_1c0;
  undefined8 *local_1b0;
  HINSTANCE__ local_1a8 [6];
  HINSTANCE__ local_190 [6];
  longlong local_178 [30];
  undefined8 local_88 [8];
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStackY_208;
  local_1d0 = (undefined1 (*) [32])0x0;
  lStack_1c8 = 0;
  local_1c0 = 0;
  local_1b0 = param_1;
  FUN_14001ce1c(&local_1d0,10);
  SetLastError(0);
  pWVar8 = param_2;
  if (7 < *(ulonglong *)(param_2 + 0xc)) {
    pWVar8 = *(LPCWSTR *)param_2;
  }
  DVar1 = GetEnvironmentVariableW
                    (pWVar8,(LPWSTR)local_1d0,(DWORD)(lStack_1c8 - (longlong)local_1d0 >> 1));
  DVar2 = GetLastError();
  if (DVar2 == 0xcb) {
    if (param_3 == (undefined1 *)0x0) {
      plVar4 = FUN_1400034a4(local_178);
      DVar1 = GetLastError();
      plVar4 = FUN_1400015f4(plVar4,"GetEnvironmentVariable(");
      plVar4 = FUN_140003ec4(plVar4,(undefined8 *)param_2);
      plVar4 = FUN_1400015f4(plVar4,") failed. Variable not set");
      pHVar5 = FUN_14001e7d8(local_1a8,(longlong)plVar4,(LPCWSTR)GetEnvironmentVariableW_exref,DVar1
                             ,"System error");
      puVar6 = FUN_1400032c0((undefined8 *)local_190,
                             "s\\open\\src\\jdk.jpackage\\windows\\native\\common\\WinSysInfo.cpp",
                             "SysInfo::`anonymous-namespace\'::getEnvVariableImpl",0xa3);
      FUN_1400171f0(local_88,(longlong *)pHVar5,puVar6);
                    /* WARNING: Subroutine does not return */
      _CxxThrowException(local_88,(ThrowInfo *)&DAT_14006f5a8);
    }
LAB_140022f41:
    *param_3 = 1;
    *param_1 = 0;
    param_1[1] = 0;
    param_1[2] = 0;
    param_1[3] = 7;
    *(undefined2 *)param_1 = 0;
  }
  else {
    if ((ulonglong)(lStack_1c8 - (longlong)local_1d0 >> 1) < (ulonglong)DVar1) {
      FUN_14001cebc((longlong *)&local_1d0,(ulonglong)DVar1);
      pWVar8 = param_2;
      if (7 < *(ulonglong *)(param_2 + 0xc)) {
        pWVar8 = *(LPCWSTR *)param_2;
      }
      GetEnvironmentVariableW
                (pWVar8,(LPWSTR)local_1d0,(DWORD)(lStack_1c8 - (longlong)local_1d0 >> 1));
      DVar1 = GetLastError();
      if (DVar1 != 0) {
        if (param_3 == (undefined1 *)0x0) {
          plVar4 = FUN_1400034a4(local_178);
          DVar1 = GetLastError();
          plVar4 = FUN_1400015f4(plVar4,"GetEnvironmentVariable(");
          plVar4 = FUN_140003ec4(plVar4,(undefined8 *)param_2);
          plVar4 = FUN_1400015f4(plVar4,") failed");
          pHVar5 = FUN_14001e7d8(local_190,(longlong)plVar4,(LPCWSTR)GetEnvironmentVariableW_exref,
                                 DVar1,"System error");
          puVar6 = FUN_1400032c0((undefined8 *)local_1a8,
                                 "s\\open\\src\\jdk.jpackage\\windows\\native\\common\\WinSysInfo.cpp"
                                 ,"SysInfo::`anonymous-namespace\'::getEnvVariableImpl",0xaf);
          FUN_1400171f0(local_88,(longlong *)pHVar5,puVar6);
                    /* WARNING: Subroutine does not return */
          _CxxThrowException(local_88,(ThrowInfo *)&DAT_14006f5a8);
        }
        goto LAB_140022f41;
      }
    }
    pauVar7 = local_1d0;
    if (param_3 != (undefined1 *)0x0) {
      *param_3 = 0;
    }
    *param_1 = 0;
    param_1[1] = 0;
    param_1[2] = 0;
    param_1[3] = 0;
    uVar3 = FUN_14002d22c(local_1d0);
    FUN_140001934(param_1,(undefined8 *)pauVar7,uVar3);
  }
  if (local_1d0 != (undefined1 (*) [32])0x0) {
    pauVar7 = local_1d0;
    if ((0xfff < (ulonglong)((local_1c0 - (longlong)local_1d0 >> 1) * 2)) &&
       (pauVar7 = *(undefined1 (**) [32])((longlong)local_1d0[-1] + 0x18),
       0x1f < (ulonglong)((longlong)local_1d0 + (-8 - (longlong)pauVar7)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pauVar7);
  }
  return param_1;
}

