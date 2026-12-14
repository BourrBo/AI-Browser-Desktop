// FUN_14001e58c @ 14001e58c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

void FUN_14001e58c(undefined8 *param_1,LPCSTR param_2,char param_3)

{
  DWORD DVar1;
  FARPROC pFVar2;
  longlong *plVar3;
  HMODULE pHVar4;
  undefined8 *puVar5;
  LPCSTR lpProcName;
  undefined1 auStackY_1b8 [32];
  HINSTANCE__ local_188 [6];
  undefined8 local_170 [3];
  longlong local_158 [30];
  undefined8 local_68 [8];
  ulonglong local_28;
  
  local_28 = DAT_140071348 ^ (ulonglong)auStackY_1b8;
  lpProcName = param_2;
  if (0xf < *(ulonglong *)(param_2 + 0x18)) {
    lpProcName = *(LPCSTR *)param_2;
  }
  pFVar2 = GetProcAddress((HMODULE)param_1[4],lpProcName);
  if ((param_3 != '\0') && (pFVar2 == (FARPROC)0x0)) {
    plVar3 = FUN_1400034a4(local_158);
    DVar1 = GetLastError();
    plVar3 = FUN_1400015f4(plVar3,"GetProcAddress(");
    plVar3 = FUN_140003ec4(plVar3,param_1);
    plVar3 = FUN_1400015f4(plVar3,", ");
    plVar3 = FUN_140009f54(plVar3,param_2);
    plVar3 = FUN_1400015f4(plVar3,") failed");
    pHVar4 = FUN_14001e7d8(local_188,(longlong)plVar3,(LPCWSTR)GetProcAddress_exref,DVar1,
                           "System error");
    puVar5 = FUN_1400032c0(local_170,
                           "s\\open\\src\\jdk.jpackage\\windows\\native\\common\\WinDll.cpp",
                           "Dll::getFunction",0x46);
    FUN_1400171f0(local_68,(longlong *)pHVar4,puVar5);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_68,(ThrowInfo *)&DAT_14006f5a8);
  }
  return;
}

