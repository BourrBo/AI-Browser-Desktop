// FUN_140002d94 @ 140002d94

undefined8 * FUN_140002d94(undefined8 *param_1,longlong *param_2,undefined8 *param_3)

{
  *param_1 = JpErrorBase::vftable;
  param_1[1] = std::exception::vftable;
  param_1[2] = 0;
  param_1[3] = 0;
  __std_exception_copy(param_2 + 1,param_1 + 2);
  *param_1 = JpError<std::runtime_error>::vftable;
  param_1[1] = JpError<std::runtime_error>::vftable;
  FUN_140015eb8(param_1 + 4,param_2,param_3);
  return param_1;
}

