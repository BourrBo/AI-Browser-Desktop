// FUN_14002348c @ 14002348c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

void FUN_14002348c(LPCWSTR param_1,LPCWSTR param_2)

{
  BOOL BVar1;
  DWORD DVar2;
  longlong *plVar3;
  HMODULE pHVar4;
  undefined8 *puVar5;
  LPCWSTR lpName;
  LPCWSTR lpValue;
  undefined1 auStackY_1b8 [32];
  HINSTANCE__ local_188 [6];
  undefined8 local_170 [3];
  longlong local_158 [30];
  undefined8 local_68 [8];
  ulonglong local_28;
  
  local_28 = DAT_140071348 ^ (ulonglong)auStackY_1b8;
  lpValue = param_2;
  if (7 < *(ulonglong *)(param_2 + 0xc)) {
    lpValue = *(LPCWSTR *)param_2;
  }
  lpName = param_1;
  if (7 < *(ulonglong *)(param_1 + 0xc)) {
    lpName = *(LPCWSTR *)param_1;
  }
  BVar1 = SetEnvironmentVariableW(lpName,lpValue);
  if (BVar1 != 0) {
    return;
  }
  plVar3 = FUN_1400034a4(local_158);
  DVar2 = GetLastError();
  plVar3 = FUN_1400015f4(plVar3,"SetEnvironmentVariable(");
  plVar3 = FUN_140003ec4(plVar3,(undefined8 *)param_1);
  plVar3 = FUN_1400015f4(plVar3,", ");
  plVar3 = FUN_140003ec4(plVar3,(undefined8 *)param_2);
  plVar3 = FUN_1400015f4(plVar3,") failed");
  pHVar4 = FUN_14001e7d8(local_188,(longlong)plVar3,(LPCWSTR)SetEnvironmentVariableW_exref,DVar2,
                         "System error");
  puVar5 = FUN_1400032c0(local_170,
                         "s\\open\\src\\jdk.jpackage\\windows\\native\\common\\WinSysInfo.cpp",
                         "SysInfo::setEnvVariable",0x7b);
  FUN_1400171f0(local_68,(longlong *)pHVar4,puVar5);
                    /* WARNING: Subroutine does not return */
  _CxxThrowException(local_68,(ThrowInfo *)&DAT_14006f5a8);
}

