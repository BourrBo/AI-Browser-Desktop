// FUN_140004438 @ 140004438

undefined8 * FUN_140004438(undefined8 *param_1,uint param_2)

{
  *param_1 = std::exception::vftable;
  __std_exception_destroy(param_1 + 1);
  if ((param_2 & 1) != 0) {
    thunk_FUN_14002d0c8(param_1);
  }
  return param_1;
}

