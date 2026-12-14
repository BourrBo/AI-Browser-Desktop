// FUN_140023654 @ 140023654

undefined8 * FUN_140023654(undefined8 *param_1,undefined8 param_2)

{
  undefined8 uVar1;
  undefined *puVar2;
  
  *param_1 = WithExtraLogAppender::vftable;
  puVar2 = FUN_14001c8bc();
  param_1[1] = *(undefined8 *)(puVar2 + 8);
  puVar2 = FUN_14001c8bc();
  uVar1 = *(undefined8 *)(puVar2 + 8);
  param_1[2] = TeeLogAppender::vftable;
  param_1[3] = uVar1;
  param_1[4] = param_2;
  puVar2 = FUN_14001c8bc();
  *(undefined8 **)(puVar2 + 8) = param_1 + 2;
  return param_1;
}

