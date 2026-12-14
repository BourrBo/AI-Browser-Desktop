// FUN_140009fb8 @ 140009fb8

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined1 FUN_140009fb8(undefined8 *param_1,undefined8 *param_2)

{
  undefined1 (*pauVar1) [32];
  ulonglong uVar2;
  short ****ppppsVar3;
  longlong lVar4;
  undefined1 uVar5;
  undefined8 ****ppppuVar6;
  longlong lVar7;
  undefined1 auStack_88 [32];
  short ***local_68;
  undefined8 uStack_60;
  longlong local_58;
  ulonglong uStack_50;
  undefined8 ***local_48;
  undefined8 uStack_40;
  longlong local_38;
  ulonglong uStack_30;
  ulonglong local_28;
  
  local_28 = DAT_140071348 ^ (ulonglong)auStack_88;
  pauVar1 = (undefined1 (*) [32])*param_2;
  local_68 = (short ***)0x0;
  uStack_60 = 0;
  local_58 = 0;
  uStack_50 = 0;
  uVar2 = FUN_14002d22c(pauVar1);
  FUN_140001934(&local_68,(undefined8 *)pauVar1,uVar2);
  pauVar1 = (undefined1 (*) [32])*param_1;
  local_48 = (undefined8 ****)0x0;
  uStack_40 = 0;
  local_38 = 0;
  uStack_30 = 0;
  uVar2 = FUN_14002d22c(pauVar1);
  FUN_140001934(&local_48,(undefined8 *)pauVar1,uVar2);
  ppppsVar3 = &local_68;
  if (7 < uStack_50) {
    ppppsVar3 = (short ****)local_68;
  }
  ppppuVar6 = &local_48;
  if (7 < uStack_30) {
    ppppuVar6 = (undefined8 ****)local_48;
  }
  if (local_38 == local_58) {
    uVar5 = 1;
    if (local_38 != 0) {
      lVar7 = (longlong)ppppuVar6 - (longlong)ppppsVar3;
      lVar4 = local_38;
      do {
        if (*(short *)(lVar7 + (longlong)ppppsVar3) != *(short *)ppppsVar3) goto LAB_14000a082;
        ppppsVar3 = (short ****)((longlong)ppppsVar3 + 2);
        lVar4 = lVar4 + -1;
      } while (lVar4 != 0);
    }
  }
  else {
LAB_14000a082:
    uVar5 = 0;
  }
  if (7 < uStack_30) {
    ppppuVar6 = (undefined8 ****)local_48;
    if ((0xfff < uStack_30 * 2 + 2) &&
       (ppppuVar6 = (undefined8 ****)local_48[-1],
       0x1f < (ulonglong)((longlong)local_48 + (-8 - (longlong)ppppuVar6)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppppuVar6);
  }
  local_38 = _DAT_140055c10;
  uStack_30 = _UNK_140055c18;
  local_48 = (undefined8 ***)((ulonglong)local_48 & 0xffffffffffff0000);
  if (7 < uStack_50) {
    ppppsVar3 = (short ****)local_68;
    if ((0xfff < uStack_50 * 2 + 2) &&
       (ppppsVar3 = (short ****)local_68[-1],
       0x1f < (ulonglong)((longlong)local_68 + (-8 - (longlong)ppppsVar3)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppppsVar3);
  }
  return uVar5;
}

