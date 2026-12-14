// FUN_14001e200 @ 14001e200

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

HMODULE FUN_14001e200(HMODULE param_1,longlong param_2)

{
  undefined8 uVar1;
  undefined8 *puVar2;
  LPVOID pvVar3;
  undefined1 auStack_98 [32];
  undefined4 local_78;
  HMODULE local_70;
  undefined8 *local_68;
  ulonglong local_60;
  HMODULE local_50;
  LPVOID local_48;
  undefined8 uStack_40;
  undefined8 local_38;
  ulonglong uStack_30;
  ulonglong local_28;
  
  local_28 = DAT_140071348 ^ (ulonglong)auStack_98;
  *(undefined8 *)param_1 = 0;
  *(undefined8 *)(param_1 + 2) = 0;
  *(undefined8 *)(param_1 + 4) = 0;
  *(undefined8 *)(param_1 + 6) = 7;
  *(undefined2 *)&param_1->unused = 0;
  local_78 = 4;
  local_70 = param_1;
  local_50 = param_1;
  FUN_1400045c0(param_2 + 8,(longlong *)&local_68);
  if (local_68 != (undefined8 *)0x0) {
    FID_conflict_assign((longlong *)param_1,local_68,local_60);
  }
  uStack_40 = 0;
  local_38 = _DAT_140055c10;
  uStack_30 = _UNK_140055c18;
  local_48 = (LPVOID)0x0;
  local_78 = 0x23;
  FUN_1400045c0(param_2 + 8,(longlong *)&local_68);
  if (local_68 != (undefined8 *)0x0) {
    FID_conflict_assign((longlong *)&local_48,local_68,local_60);
  }
  puVar2 = FUN_14001e6bc(&local_70,(LPCWSTR)&local_48);
  uVar1 = *puVar2;
  *puVar2 = 0;
  *(undefined8 *)(param_1 + 8) = uVar1;
  if (local_70 != (HMODULE)0x0) {
    FreeLibrary(local_70);
  }
  if (7 < uStack_30) {
    pvVar3 = local_48;
    if ((0xfff < uStack_30 * 2 + 2) &&
       (pvVar3 = *(LPVOID *)((longlong)local_48 + -8),
       0x1f < (ulonglong)((longlong)local_48 + (-8 - (longlong)pvVar3)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar3);
  }
  return param_1;
}

