// FUN_14001e6bc @ 14001e6bc

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined8 * FUN_14001e6bc(undefined8 *param_1,LPCWSTR param_2)

{
  DWORD DVar1;
  HMODULE pHVar2;
  longlong *plVar3;
  undefined8 *puVar4;
  LPCWSTR lpLibFileName;
  undefined1 auStackY_1b8 [32];
  HINSTANCE__ local_178 [6];
  undefined8 local_160 [3];
  longlong local_148 [30];
  undefined8 local_58 [8];
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStackY_1b8;
  lpLibFileName = param_2;
  if (7 < *(ulonglong *)(param_2 + 0xc)) {
    lpLibFileName = *(LPCWSTR *)param_2;
  }
  pHVar2 = LoadLibraryW(lpLibFileName);
  if (pHVar2 != (HMODULE)0x0) {
    *param_1 = pHVar2;
    return param_1;
  }
  plVar3 = FUN_1400034a4(local_148);
  DVar1 = GetLastError();
  plVar3 = FUN_1400015f4(plVar3,"LoadLibraryW(");
  plVar3 = FUN_140003ec4(plVar3,(undefined8 *)param_2);
  plVar3 = FUN_1400015f4(plVar3,") failed");
  pHVar2 = FUN_14001e7d8(local_178,(longlong)plVar3,(LPCWSTR)LoadLibraryW_exref,DVar1,"System error"
                        );
  puVar4 = FUN_1400032c0(local_160,"s\\open\\src\\jdk.jpackage\\windows\\native\\common\\WinDll.cpp"
                         ,"`anonymous-namespace\'::loadLibrary",0x28);
  FUN_1400171f0(local_58,(longlong *)pHVar2,puVar4);
                    /* WARNING: Subroutine does not return */
  _CxxThrowException(local_58,(ThrowInfo *)&DAT_14006f5a8);
}

