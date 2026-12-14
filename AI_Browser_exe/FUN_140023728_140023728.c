// FUN_140023728 @ 140023728

undefined8 * FUN_140023728(undefined8 *param_1,uint param_2)

{
  undefined8 uVar1;
  undefined *puVar2;
  
  *param_1 = WithExtraLogAppender::vftable;
  uVar1 = param_1[1];
  puVar2 = FUN_14001c8bc();
  *(undefined8 *)(puVar2 + 8) = uVar1;
  param_1[2] = LogAppender::vftable;
  if ((param_2 & 1) != 0) {
    thunk_FUN_14002d0c8(param_1);
  }
  return param_1;
}

