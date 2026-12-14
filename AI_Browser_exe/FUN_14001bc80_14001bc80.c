// FUN_14001bc80 @ 14001bc80

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined1 (*) [32] FUN_14001bc80(undefined1 (*param_1) [32])

{
  undefined1 (*pauVar1) [32];
  undefined1 (*pauVar2) [32];
  longlong *plVar3;
  longlong *plVar4;
  LPVOID pvVar5;
  LPVOID pvVar6;
  undefined1 auStack_d8 [32];
  undefined1 (*local_b8) [32];
  undefined8 local_b0;
  undefined8 uStack_a8;
  undefined8 local_a0;
  undefined8 uStack_98;
  undefined8 local_90;
  undefined8 uStack_88;
  undefined8 local_80;
  undefined8 uStack_78;
  longlong local_70 [4];
  longlong local_50 [4];
  ulonglong local_30;
  
  local_30 = DAT_140071348 ^ (ulonglong)auStack_d8;
  local_b8 = param_1;
  FUN_14001d7b4(param_1);
  uStack_98 = _UNK_140055c18;
  local_a0 = _DAT_140055c10;
  pauVar1 = param_1 + 1;
  pauVar2 = param_1 + 2;
  plVar3 = (longlong *)(param_1[3] + 8);
  *(undefined8 *)*pauVar1 = 0;
  *(undefined8 *)(param_1[1] + 8) = 0;
  *(undefined8 *)(param_1[1] + 0x10) = 0;
  plVar4 = (longlong *)(param_1[4] + 8);
  *(undefined8 *)(param_1[1] + 0x18) = 7;
  *(undefined2 *)*pauVar1 = 0;
  *(undefined8 *)*pauVar2 = 0;
  *(undefined8 *)(param_1[2] + 8) = 0;
  *(undefined8 *)(param_1[2] + 0x10) = 0;
  *(undefined8 *)(param_1[2] + 0x18) = 7;
  *(undefined2 *)*pauVar2 = 0;
  *plVar3 = 0;
  *(undefined8 *)(param_1[3] + 0x10) = 0;
  *(undefined8 *)(param_1[3] + 0x18) = 0;
  *(undefined8 *)param_1[4] = 7;
  *(undefined2 *)plVar3 = 0;
  *plVar4 = 0;
  *(undefined8 *)(param_1[4] + 0x10) = 0;
  *(undefined8 *)(param_1[4] + 0x18) = 0;
  *(undefined8 *)param_1[5] = 7;
  *(undefined2 *)plVar4 = 0;
  uStack_a8 = 0;
  local_b0 = 0;
  if (pauVar1 != (undefined1 (*) [32])&local_b0) {
    if (7 < *(ulonglong *)(param_1[1] + 0x18)) {
      pvVar5 = *(LPVOID *)*pauVar1;
      pvVar6 = pvVar5;
      if ((0xfff < *(ulonglong *)(param_1[1] + 0x18) * 2 + 2) &&
         (pvVar6 = *(LPVOID *)((longlong)pvVar5 + -8),
         0x1f < (ulonglong)((longlong)pvVar5 + (-8 - (longlong)pvVar6)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pvVar6);
    }
    *(undefined8 *)(param_1[1] + 0x10) = 0;
    *(undefined8 *)(param_1[1] + 0x18) = 7;
    *(undefined2 *)*pauVar1 = 0;
    FUN_140027850((undefined8 *)pauVar1,&local_b0,0x20);
  }
  uStack_88 = 0;
  local_90 = 0;
  local_80 = _DAT_140055c10;
  uStack_78 = _UNK_140055c18;
  if (pauVar2 != (undefined1 (*) [32])&local_90) {
    if (7 < *(ulonglong *)(param_1[2] + 0x18)) {
      pvVar5 = *(LPVOID *)*pauVar2;
      pvVar6 = pvVar5;
      if ((0xfff < *(ulonglong *)(param_1[2] + 0x18) * 2 + 2) &&
         (pvVar6 = *(LPVOID *)((longlong)pvVar5 + -8),
         0x1f < (ulonglong)((longlong)pvVar5 + (-8 - (longlong)pvVar6)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pvVar6);
    }
    *(undefined8 *)(param_1[2] + 0x10) = 0;
    *(undefined8 *)(param_1[2] + 0x18) = 7;
    *(undefined2 *)*pauVar2 = 0;
    FUN_140027850((undefined8 *)pauVar2,&local_90,0x20);
  }
  local_70[1] = 0;
  local_70[0] = 0;
  local_70[2] = _DAT_140055c10;
  local_70[3] = _UNK_140055c18;
  if (plVar3 != local_70) {
    if (7 < *(ulonglong *)param_1[4]) {
      pvVar5 = (LPVOID)*plVar3;
      pvVar6 = pvVar5;
      if ((0xfff < *(ulonglong *)param_1[4] * 2 + 2) &&
         (pvVar6 = *(LPVOID *)((longlong)pvVar5 + -8),
         0x1f < (ulonglong)((longlong)pvVar5 + (-8 - (longlong)pvVar6)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pvVar6);
    }
    *(undefined8 *)(param_1[3] + 0x18) = 0;
    *(undefined8 *)param_1[4] = 7;
    *(undefined2 *)plVar3 = 0;
    FUN_140027850(plVar3,local_70,0x20);
  }
  local_50[1] = 0;
  local_50[0] = 0;
  local_50[2] = _DAT_140055c10;
  local_50[3] = _UNK_140055c18;
  if (plVar4 != local_50) {
    if (7 < *(ulonglong *)param_1[5]) {
      pvVar5 = (LPVOID)*plVar4;
      pvVar6 = pvVar5;
      if ((0xfff < *(ulonglong *)param_1[5] * 2 + 2) &&
         (pvVar6 = *(LPVOID *)((longlong)pvVar5 + -8),
         0x1f < (ulonglong)((longlong)pvVar5 + (-8 - (longlong)pvVar6)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pvVar6);
    }
    *(undefined8 *)(param_1[4] + 0x18) = 0;
    *(undefined8 *)param_1[5] = 7;
    *(undefined2 *)plVar4 = 0;
    FUN_140027850(plVar4,local_50,0x20);
  }
  return param_1;
}

