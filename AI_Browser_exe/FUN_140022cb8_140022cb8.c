// FUN_140022cb8 @ 140022cb8

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

HMODULE FUN_140022cb8(void)

{
  BOOL BVar1;
  DWORD DVar2;
  longlong *plVar3;
  HMODULE pHVar4;
  undefined8 *puVar5;
  undefined1 auStackY_1a8 [32];
  HMODULE local_178;
  HINSTANCE__ local_170 [6];
  undefined8 local_158 [3];
  longlong local_140 [29];
  undefined8 local_58 [8];
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStackY_1a8;
  local_178 = (HMODULE)0x0;
  BVar1 = GetModuleHandleExW(6,(LPCWSTR)FUN_140022cb8,&local_178);
  if (BVar1 != 0) {
    return local_178;
  }
  plVar3 = FUN_1400034a4(local_140);
  DVar2 = GetLastError();
  plVar3 = FUN_1400015f4(plVar3,"GetModuleHandleExW failed");
  pHVar4 = FUN_14001e7d8(local_170,(longlong)plVar3,(LPCWSTR)GetModuleHandleExW_exref,DVar2,
                         "System error");
  puVar5 = FUN_1400032c0(local_158,
                         "s\\open\\src\\jdk.jpackage\\windows\\native\\common\\WinSysInfo.cpp",
                         "SysInfo::getCurrentModuleHandle",0x70);
  FUN_1400171f0(local_58,(longlong *)pHVar4,puVar5);
                    /* WARNING: Subroutine does not return */
  _CxxThrowException(local_58,(ThrowInfo *)&DAT_14006f5a8);
}

