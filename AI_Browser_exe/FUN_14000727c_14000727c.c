// FUN_14000727c @ 14000727c

short FUN_14000727c(longlong param_1,short param_2)

{
  longlong lVar1;
  int iVar2;
  ulonglong uVar3;
  short *psVar4;
  undefined8 *puVar5;
  longlong lVar6;
  undefined8 *puVar7;
  ulonglong uVar8;
  undefined8 *puVar9;
  
  if ((*(byte *)(param_1 + 0x70) & 2) != 0) {
    return -1;
  }
  puVar7 = (undefined8 *)0x0;
  if (param_2 == -1) {
    return 0;
  }
  uVar3 = **(ulonglong **)(param_1 + 0x40);
  iVar2 = **(int **)(param_1 + 0x58);
  uVar8 = uVar3 + (longlong)iVar2 * 2;
  if ((uVar3 != 0) && (uVar3 < uVar8)) {
    **(int **)(param_1 + 0x58) = iVar2 + -1;
    psVar4 = (short *)**(longlong **)(param_1 + 0x40);
    **(longlong **)(param_1 + 0x40) = (longlong)(psVar4 + 1);
    *psVar4 = param_2;
    *(ulonglong *)(param_1 + 0x68) = uVar3 + 2;
    return param_2;
  }
  puVar5 = (undefined8 *)**(undefined8 **)(param_1 + 0x18);
  puVar9 = puVar7;
  if ((uVar3 == 0) ||
     (puVar9 = (undefined8 *)((longlong)(uVar8 - (longlong)puVar5) >> 1),
     puVar9 < (undefined8 *)0x20)) {
    uVar8 = 0x40;
  }
  else {
    if (puVar9 < (undefined8 *)0x3fffffff) {
      uVar8 = (longlong)puVar9 * 2;
      if (0x7fffffffffffffff < uVar8) {
                    /* WARNING: Subroutine does not return */
        FUN_140004bc4();
      }
    }
    else {
      uVar8 = 0x7fffffff;
      if ((undefined8 *)0x7ffffffe < puVar9) {
        return -1;
      }
    }
    uVar8 = uVar8 * 2;
    if (0xfff < uVar8) {
      puVar7 = (undefined8 *)FUN_140001794(uVar8);
      goto LAB_140007383;
    }
    if (uVar8 == 0) goto LAB_140007383;
  }
  puVar7 = (undefined8 *)FUN_140026798(uVar8);
LAB_140007383:
  uVar3 = (longlong)puVar9 * 2;
  FUN_140027850(puVar7,puVar5,uVar3);
  lVar1 = uVar3 + (longlong)puVar7;
  *(longlong *)(param_1 + 0x68) = lVar1 + 2;
  **(undefined8 **)(param_1 + 0x20) = puVar7;
  **(longlong **)(param_1 + 0x40) = lVar1;
  **(undefined4 **)(param_1 + 0x58) = (int)((longlong)((uVar8 - lVar1) + (longlong)puVar7) >> 1);
  if ((*(byte *)(param_1 + 0x70) & 4) == 0) {
    lVar6 = *(longlong *)(param_1 + 0x68);
    lVar1 = **(longlong **)(param_1 + 0x38);
    **(undefined8 **)(param_1 + 0x18) = puVar7;
    lVar1 = (longlong)puVar7 + (lVar1 - (longlong)puVar5 >> 1) * 2;
    **(longlong **)(param_1 + 0x38) = lVar1;
    **(undefined4 **)(param_1 + 0x50) = (int)(lVar6 - lVar1 >> 1);
  }
  else {
    **(undefined8 **)(param_1 + 0x18) = puVar7;
    **(undefined8 **)(param_1 + 0x38) = 0;
    **(undefined4 **)(param_1 + 0x50) = (int)((longlong)puVar7 >> 1);
  }
  if ((*(byte *)(param_1 + 0x70) & 1) != 0) {
    puVar7 = puVar5;
    if ((0xfff < uVar3) &&
       (puVar7 = (undefined8 *)puVar5[-1],
       0x1f < (ulonglong)((longlong)puVar5 + (-8 - (longlong)puVar7)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(puVar7);
  }
  *(uint *)(param_1 + 0x70) = *(uint *)(param_1 + 0x70) | 1;
  **(int **)(param_1 + 0x58) = **(int **)(param_1 + 0x58) + -1;
  psVar4 = (short *)**(longlong **)(param_1 + 0x40);
  **(longlong **)(param_1 + 0x40) = (longlong)(psVar4 + 1);
  *psVar4 = param_2;
  return param_2;
}

