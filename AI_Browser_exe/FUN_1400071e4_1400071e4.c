// FUN_1400071e4 @ 1400071e4

undefined4 * FUN_1400071e4(undefined4 *param_1,undefined4 param_2)

{
  *param_1 = param_2;
  *(undefined ***)(param_1 + 2) = &PTR_vftable_140071000;
  return param_1;
}

