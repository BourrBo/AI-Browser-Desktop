// FUN_1400229f4 @ 1400229f4

undefined8 *
FUN_1400229f4(undefined8 *param_1,undefined8 param_2,undefined8 param_3,undefined8 *param_4,
             ulonglong param_5,undefined8 *param_6,ulonglong param_7)

{
  ulonglong uVar1;
  undefined8 *puVar2;
  ulonglong uVar3;
  ulonglong uVar4;
  
  uVar4 = 0xf;
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  param_1[3] = 0;
  uVar1 = param_5 + param_7;
  puVar2 = param_1;
  if (uVar1 < 0x10) goto LAB_140022a9a;
  uVar4 = uVar1 | 0xf;
  if (uVar4 < 0x8000000000000000) {
    if (uVar4 < 0x16) {
      uVar4 = 0x16;
    }
    uVar3 = uVar4 + 1;
    if (0xfff < uVar3) goto LAB_140022a7f;
    if (uVar3 == 0) {
      puVar2 = (undefined8 *)0x0;
    }
    else {
      puVar2 = (undefined8 *)FUN_140026798(uVar3);
    }
  }
  else {
    uVar3 = 0x8000000000000000;
    uVar4 = 0x7fffffffffffffff;
LAB_140022a7f:
    puVar2 = (undefined8 *)FUN_140001794(uVar3);
  }
  *param_1 = puVar2;
LAB_140022a9a:
  param_1[2] = uVar1;
  param_1[3] = uVar4;
  FUN_140027850(puVar2,param_4,param_5);
  FUN_140027850((undefined8 *)((longlong)puVar2 + param_5),param_6,param_7);
  *(undefined1 *)((longlong)puVar2 + uVar1) = 0;
  return param_1;
}

