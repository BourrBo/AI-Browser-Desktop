// FUN_140007cc4 @ 140007cc4

undefined1 FUN_140007cc4(undefined8 *param_1,short *param_2)

{
  undefined1 uVar1;
  short *psVar2;
  longlong lVar3;
  undefined8 *puVar4;
  longlong lVar5;
  
  psVar2 = param_2;
  if (7 < *(ulonglong *)(param_2 + 0xc)) {
    psVar2 = *(short **)param_2;
  }
  puVar4 = param_1;
  if (7 < (ulonglong)param_1[3]) {
    puVar4 = (undefined8 *)*param_1;
  }
  lVar3 = param_1[2];
  if (lVar3 == *(longlong *)(param_2 + 8)) {
    uVar1 = 0;
    if (lVar3 != 0) {
      lVar5 = (longlong)puVar4 - (longlong)psVar2;
      do {
        if (*(short *)(lVar5 + (longlong)psVar2) != *psVar2) goto LAB_140007d09;
        psVar2 = psVar2 + 1;
        lVar3 = lVar3 + -1;
        uVar1 = 0;
      } while (lVar3 != 0);
    }
  }
  else {
LAB_140007d09:
    uVar1 = 1;
  }
  return uVar1;
}

