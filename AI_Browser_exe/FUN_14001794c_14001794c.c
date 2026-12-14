// FUN_14001794c @ 14001794c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

longlong * FUN_14001794c(longlong param_1,longlong *param_2)

{
  ulonglong uVar1;
  LPVOID pvVar2;
  longlong *plVar3;
  longlong *plVar4;
  undefined1 auStack_88 [32];
  longlong *local_68;
  longlong *plStack_60;
  longlong local_58;
  longlong *local_48;
  LPVOID local_40;
  undefined8 uStack_38;
  undefined8 local_30;
  ulonglong uStack_28;
  ulonglong local_20;
  
  local_20 = DAT_140071348 ^ (ulonglong)auStack_88;
  local_68 = (longlong *)0x0;
  plStack_60 = (longlong *)0x0;
  local_58 = 0;
  local_48 = param_2;
  FUN_140001f24((longlong *)&local_68,(undefined8 *)0x0,(undefined8 *)(param_1 + 0x28));
  FUN_140016d18((longlong *)&local_68,plStack_60,*(undefined8 **)(param_1 + 0x10),
                *(longlong *)(param_1 + 0x18) - (longlong)*(undefined8 **)(param_1 + 0x10) >> 5);
  plVar4 = plStack_60;
  for (plVar3 = local_68; plVar3 != plVar4; plVar3 = plVar3 + 4) {
    FUN_140017b30(plVar3);
  }
  local_40 = (LPVOID)0x0;
  uStack_38 = 0;
  local_30 = 0;
  uStack_28 = 0;
  uVar1 = FUN_14002d22c((undefined1 (*) [32])&DAT_140056530);
  FUN_140001934(&local_40,(undefined8 *)&DAT_140056530,uVar1);
  FUN_140008f60(param_2,local_68,plStack_60,&local_40);
  if (7 < uStack_28) {
    pvVar2 = local_40;
    if ((0xfff < uStack_28 * 2 + 2) &&
       (pvVar2 = *(LPVOID *)((longlong)local_40 + -8),
       0x1f < (ulonglong)((longlong)local_40 + (-8 - (longlong)pvVar2)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar2);
  }
  plVar3 = plStack_60;
  local_40 = (LPVOID)((ulonglong)local_40 & 0xffffffffffff0000);
  local_30 = _DAT_140055c10;
  uStack_28 = _UNK_140055c18;
  plVar4 = local_68;
  if (local_68 != (longlong *)0x0) {
    for (; plVar4 != plVar3; plVar4 = plVar4 + 4) {
      FID_conflict__Tidy_deallocate(plVar4);
    }
    plVar4 = local_68;
    if ((0xfff < (local_58 - (longlong)local_68 & 0xffffffffffffffe0U)) &&
       (plVar4 = (longlong *)local_68[-1],
       0x1f < (ulonglong)((longlong)local_68 + (-8 - (longlong)plVar4)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(plVar4);
  }
  return param_2;
}

