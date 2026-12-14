// FUN_14001dd04 @ 14001dd04

undefined8 * FUN_14001dd04(undefined8 *param_1,ulonglong param_2)

{
  *param_1 = LogAppender::vftable;
  if ((param_2 & 1) != 0) {
    thunk_FUN_14002d0c8(param_1);
  }
  return param_1;
}

