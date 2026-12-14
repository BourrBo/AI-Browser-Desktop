// FUN_140019938 @ 140019938

undefined8 * FUN_140019938(longlong *param_1,longlong param_2,longlong param_3,undefined8 *param_4)

{
  ulonglong uVar1;
  undefined8 *puVar2;
  longlong lVar3;
  longlong lVar4;
  longlong lVar5;
  longlong lVar6;
  
  lVar5 = 0;
  if (param_2 != 0) {
    lVar5 = *(longlong *)(param_2 + param_3);
  }
  lVar4 = *param_1;
  lVar3 = 0;
  if (0x1f < (ulonglong)(param_1[1] - lVar4)) {
    lVar6 = 0;
    do {
      puVar2 = (undefined8 *)(lVar6 + lVar4);
      uVar1 = puVar2[2] * 2 + 2;
      if (param_2 != 0) {
        if (7 < (ulonglong)puVar2[3]) {
          puVar2 = (undefined8 *)*puVar2;
        }
        FUN_140027850(param_4,puVar2,uVar1);
        *(undefined8 **)(lVar5 + lVar3 * 8) = param_4;
      }
      lVar4 = *param_1;
      param_4 = (undefined8 *)((longlong)param_4 + uVar1);
      lVar3 = lVar3 + 1;
      lVar6 = lVar6 + 0x20;
    } while (lVar3 != param_1[1] - lVar4 >> 5);
  }
  return param_4;
}

