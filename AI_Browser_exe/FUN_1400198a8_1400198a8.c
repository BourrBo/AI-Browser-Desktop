// FUN_1400198a8 @ 1400198a8

undefined8 * FUN_1400198a8(undefined8 *param_1,undefined8 *param_2,undefined8 *param_3)

{
  undefined8 *puVar1;
  longlong lVar2;
  undefined8 *puVar3;
  
  if (param_1 != param_2) {
    lVar2 = (longlong)param_3 - (longlong)param_1;
    puVar3 = param_1 + 3;
    do {
      *param_3 = 0;
      param_3[1] = 0;
      *(undefined8 *)((longlong)puVar3 + lVar2 + -8) = 0;
      *(undefined8 *)((longlong)puVar3 + lVar2) = 0;
      FUN_140027850(param_3,puVar3 + -3,0x20);
      puVar3[-1] = 0;
      param_3 = param_3 + 4;
      *puVar3 = 0xf;
      *(undefined1 *)(puVar3 + -3) = 0;
      puVar1 = puVar3 + 1;
      puVar3 = puVar3 + 4;
    } while (puVar1 != param_2);
  }
  return param_3;
}

