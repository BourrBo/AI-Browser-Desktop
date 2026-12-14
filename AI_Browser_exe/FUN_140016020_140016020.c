// FUN_140016020 @ 140016020

int FUN_140016020(longlong param_1,int param_2)

{
  int iVar1;
  ulonglong uVar2;
  undefined1 *puVar3;
  undefined8 *puVar4;
  undefined8 uVar5;
  undefined8 *puVar6;
  longlong lVar7;
  ulonglong uVar8;
  ulonglong uVar9;
  
  if ((*(byte *)(param_1 + 0x70) & 2) != 0) {
    return -1;
  }
  if (param_2 == -1) {
    return 0;
  }
  uVar2 = **(ulonglong **)(param_1 + 0x40);
  iVar1 = **(int **)(param_1 + 0x58);
  uVar8 = uVar2 + (longlong)iVar1;
  if ((uVar2 != 0) && (uVar2 < uVar8)) {
    **(int **)(param_1 + 0x58) = iVar1 + -1;
    puVar3 = (undefined1 *)**(longlong **)(param_1 + 0x40);
    **(longlong **)(param_1 + 0x40) = (longlong)(puVar3 + 1);
    *puVar3 = (char)param_2;
    *(ulonglong *)(param_1 + 0x68) = uVar2 + 1;
    return param_2;
  }
  uVar9 = 0x20;
  puVar4 = (undefined8 *)**(undefined8 **)(param_1 + 0x18);
  uVar8 = -(ulonglong)(uVar2 != 0) & uVar8 - (longlong)puVar4;
  if (uVar8 < 0x20) {
LAB_1400160d0:
    puVar6 = (undefined8 *)FUN_140026798(uVar9);
  }
  else {
    if (uVar8 < 0x3fffffff) {
      uVar9 = uVar8 * 2;
      if (uVar9 < 0x1000) {
        if (uVar9 == 0) {
          puVar6 = (undefined8 *)0x0;
          goto LAB_1400160f8;
        }
        goto LAB_1400160d0;
      }
    }
    else {
      uVar9 = 0x7fffffff;
      if (0x7ffffffe < uVar8) {
        return -1;
      }
    }
    puVar6 = (undefined8 *)FUN_140001794(uVar9);
  }
LAB_1400160f8:
  FUN_140027850(puVar6,puVar4,uVar8);
  lVar7 = uVar8 + (longlong)puVar6;
  *(longlong *)(param_1 + 0x68) = lVar7 + 1;
  **(undefined8 **)(param_1 + 0x20) = puVar6;
  **(longlong **)(param_1 + 0x40) = lVar7;
  **(int **)(param_1 + 0x58) = ((int)puVar6 - (int)lVar7) + (int)uVar9;
  if ((*(byte *)(param_1 + 0x70) & 4) == 0) {
    uVar5 = *(undefined8 *)(param_1 + 0x68);
    lVar7 = (**(longlong **)(param_1 + 0x38) - (longlong)puVar4) + (longlong)puVar6;
    **(undefined8 **)(param_1 + 0x18) = puVar6;
    **(longlong **)(param_1 + 0x38) = lVar7;
    **(int **)(param_1 + 0x50) = (int)uVar5 - (int)lVar7;
  }
  else {
    **(undefined8 **)(param_1 + 0x18) = puVar6;
    **(undefined8 **)(param_1 + 0x38) = 0;
    **(int **)(param_1 + 0x50) = (int)puVar6;
  }
  if ((*(byte *)(param_1 + 0x70) & 1) != 0) {
    puVar6 = puVar4;
    if ((0xfff < uVar8) &&
       (puVar6 = (undefined8 *)puVar4[-1],
       0x1f < (ulonglong)((longlong)puVar4 + (-8 - (longlong)puVar6)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(puVar6);
  }
  *(uint *)(param_1 + 0x70) = *(uint *)(param_1 + 0x70) | 1;
  **(int **)(param_1 + 0x58) = **(int **)(param_1 + 0x58) + -1;
  puVar3 = (undefined1 *)**(longlong **)(param_1 + 0x40);
  **(longlong **)(param_1 + 0x40) = (longlong)(puVar3 + 1);
  *puVar3 = (char)param_2;
  return param_2;
}

