// FUN_140022768 @ 140022768

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 * FUN_140022768(undefined8 *param_1,undefined *param_2,undefined8 *param_3)

{
  uint uVar1;
  DWORD DVar2;
  ulonglong uVar3;
  undefined8 *puVar4;
  undefined8 *puVar5;
  LPCSTR pCVar6;
  HMODULE pHVar7;
  LPVOID pvVar8;
  undefined1 (*pauVar9) [32];
  int iVar10;
  undefined1 auStackY_248 [32];
  undefined1 (*local_210) [32];
  longlong lStack_208;
  longlong local_200;
  undefined8 *local_1f0;
  HINSTANCE__ local_1e8 [6];
  longlong local_1d0 [29];
  LPVOID local_e8;
  undefined8 uStack_e0;
  undefined8 local_d8;
  ulonglong uStack_d0;
  undefined8 local_c8 [8];
  undefined8 local_88 [8];
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStackY_248;
  iVar10 = 0;
  local_210 = (undefined1 (*) [32])0x0;
  lStack_208 = 0;
  local_200 = 0;
  local_1f0 = param_1;
  FUN_14001ce1c(&local_210,0x104);
  while( true ) {
    uVar1 = (*(code *)param_2)(local_210,lStack_208 - (longlong)local_210 >> 1);
    pauVar9 = local_210;
    if (uVar1 == 0) {
      pCVar6 = (LPCSTR)FUN_140022664(local_c8,param_3," failed");
      FUN_140009a14(local_1d0,pCVar6);
      DVar2 = GetLastError();
      pHVar7 = FUN_14001e7d8(local_1e8,(longlong)local_1d0,(LPCWSTR)param_2,DVar2,"System error");
      puVar4 = FUN_1400032c0(&local_e8,
                             "s\\open\\src\\jdk.jpackage\\windows\\native\\common\\WinSysInfo.cpp",
                             "SysInfo::`anonymous-namespace\'::getSystemDirImpl",0x37);
      FUN_1400171f0(local_88,(longlong *)pHVar7,puVar4);
                    /* WARNING: Subroutine does not return */
      _CxxThrowException(local_88,(ThrowInfo *)&DAT_14006f5a8);
    }
    if ((ulonglong)uVar1 < (ulonglong)(lStack_208 - (longlong)local_210 >> 1)) break;
    FUN_14001cebc((longlong *)&local_210,(ulonglong)(uVar1 + 1));
    iVar10 = iVar10 + 1;
    if (1 < iVar10) {
      puVar4 = FUN_1400226e8(&local_e8,"Unexpected reply from",param_3);
      puVar5 = FUN_1400032c0((undefined8 *)local_1e8,
                             "s\\open\\src\\jdk.jpackage\\windows\\native\\common\\WinSysInfo.cpp",
                             "SysInfo::`anonymous-namespace\'::getSystemDirImpl",0x3e);
      FUN_1400070b4(local_c8,puVar4,puVar5);
                    /* WARNING: Subroutine does not return */
      _CxxThrowException(local_c8,(ThrowInfo *)&DAT_14006f4c0);
    }
  }
  local_e8 = (LPVOID)0x0;
  uStack_e0 = 0;
  local_d8 = 0;
  uStack_d0 = 0;
  uVar3 = FUN_14002d22c(local_210);
  FUN_140001934(&local_e8,(undefined8 *)pauVar9,uVar3);
  FUN_1400192a0(param_1,&local_e8);
  if (7 < uStack_d0) {
    pvVar8 = local_e8;
    if ((0xfff < uStack_d0 * 2 + 2) &&
       (pvVar8 = *(LPVOID *)((longlong)local_e8 + -8),
       0x1f < (ulonglong)((longlong)local_e8 + (-8 - (longlong)pvVar8)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar8);
  }
  local_d8 = _DAT_140055c10;
  uStack_d0 = _UNK_140055c18;
  local_e8 = (LPVOID)((ulonglong)local_e8 & 0xffffffffffff0000);
  if (local_210 != (undefined1 (*) [32])0x0) {
    pauVar9 = local_210;
    if ((0xfff < (ulonglong)((local_200 - (longlong)local_210 >> 1) * 2)) &&
       (pauVar9 = *(undefined1 (**) [32])(local_210[-1] + 0x18),
       0x1f < (ulonglong)((longlong)local_210 + (-8 - (longlong)pauVar9)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pauVar9);
  }
  return param_1;
}

