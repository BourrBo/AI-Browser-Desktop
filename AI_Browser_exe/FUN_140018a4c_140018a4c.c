// FUN_140018a4c @ 140018a4c

undefined8 * FUN_140018a4c(undefined8 *param_1,ulonglong param_2,ulonglong param_3)

{
  longlong lVar1;
  longlong lVar2;
  undefined2 *puVar3;
  undefined8 *puVar4;
  
  lVar2 = param_1[2];
  if ((ulonglong)(param_1[3] - lVar2) < param_2) {
    param_1 = FUN_140018654(param_1,param_2,param_3 & 0xffffffffffffff00,param_2,(short)param_3);
  }
  else {
    lVar1 = lVar2 + param_2;
    param_1[2] = lVar1;
    puVar4 = param_1;
    if (7 < (ulonglong)param_1[3]) {
      puVar4 = (undefined8 *)*param_1;
    }
    puVar3 = (undefined2 *)((longlong)puVar4 + lVar2 * 2);
    if (param_2 != 0) {
      for (; param_2 != 0; param_2 = param_2 - 1) {
        *puVar3 = (short)param_3;
        puVar3 = puVar3 + 1;
      }
    }
    *(undefined2 *)((longlong)puVar4 + lVar1 * 2) = 0;
  }
  return param_1;
}

