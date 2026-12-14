// FUN_14001ffc0 @ 14001ffc0

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_14001ffc0(undefined8 *param_1,longlong param_2,LPCWSTR param_3)

{
  LPVOID *ppvVar1;
  longlong *plVar2;
  LPVOID pvVar3;
  undefined8 *puVar4;
  undefined1 auStack_c8 [32];
  undefined8 *local_a8;
  longlong local_98;
  LPVOID local_88;
  undefined8 uStack_80;
  undefined8 local_78;
  ulonglong uStack_70;
  LPVOID local_68;
  undefined8 uStack_60;
  longlong local_58;
  ulonglong local_50;
  LPVOID local_48;
  undefined8 uStack_40;
  undefined8 local_38;
  ulonglong uStack_30;
  ulonglong local_28;
  
  local_28 = DAT_140071348 ^ (ulonglong)auStack_c8;
  uStack_60 = 0;
  local_58 = 0;
  local_50 = 7;
  local_68 = (LPVOID)0x0;
  local_a8 = param_1;
  local_98 = param_2;
  ppvVar1 = (LPVOID *)FUN_140022e80(&local_48,param_3);
  if (&local_68 != ppvVar1) {
    if (7 < local_50) {
      pvVar3 = local_68;
      if ((0xfff < local_50 * 2 + 2) &&
         (pvVar3 = *(LPVOID *)((longlong)local_68 + -8),
         0x1f < (ulonglong)((longlong)local_68 + (-8 - (longlong)pvVar3)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pvVar3);
    }
    local_58 = 0;
    local_50 = 7;
    local_68 = (LPVOID)((ulonglong)local_68 & 0xffffffffffff0000);
    FUN_140027850(&local_68,ppvVar1,0x20);
    ppvVar1[2] = (LPVOID)0x0;
    ppvVar1[3] = (LPVOID)0x7;
    *(undefined2 *)ppvVar1 = 0;
  }
  FID_conflict__Tidy_deallocate((longlong *)&local_48);
  if (local_58 != 0) {
    local_88 = (LPVOID)0x0;
    uStack_80 = 0;
    local_78 = 0;
    uStack_70 = 0;
    local_48 = (LPVOID)0x0;
    uStack_40 = 0;
    local_38 = 0;
    uStack_30 = 0;
    puVar4 = param_1;
    if (7 < (ulonglong)param_1[3]) {
      puVar4 = (undefined8 *)*param_1;
    }
    FUN_140001b00(&local_48,puVar4,param_1[2]);
    uStack_80 = 0;
    local_78 = _DAT_140055c10;
    uStack_70 = _UNK_140055c18;
    local_88 = (LPVOID)0x0;
    plVar2 = FUN_140003ef0((longlong *)&local_88,(short *)&local_68);
    plVar2 = FUN_140003ef0(plVar2,(short *)&local_48);
    FUN_14001ff50(local_98,plVar2);
    if (7 < uStack_70) {
      pvVar3 = local_88;
      if ((0xfff < uStack_70 * 2 + 2) &&
         (pvVar3 = *(LPVOID *)((longlong)local_88 + -8),
         0x1f < (ulonglong)((longlong)local_88 + (-8 - (longlong)pvVar3)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pvVar3);
    }
    local_78 = _DAT_140055c10;
    uStack_70 = _UNK_140055c18;
    local_88 = (LPVOID)((ulonglong)local_88 & 0xffffffffffff0000);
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
  }
  if (7 < local_50) {
    pvVar3 = local_68;
    if ((0xfff < local_50 * 2 + 2) &&
       (pvVar3 = *(LPVOID *)((longlong)local_68 + -8),
       0x1f < (ulonglong)((longlong)local_68 + (-8 - (longlong)pvVar3)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar3);
  }
  return;
}

