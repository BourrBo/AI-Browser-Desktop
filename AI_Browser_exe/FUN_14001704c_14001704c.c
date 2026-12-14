// FUN_14001704c @ 14001704c

longlong * FUN_14001704c(longlong *param_1,longlong *param_2,longlong *param_3)

{
  for (; param_1 != param_2; param_1 = param_1 + 4) {
    if (param_3 != param_1) {
      FID_conflict__Tidy_deallocate(param_3);
      FUN_140027850(param_3,param_1,0x20);
      param_1[2] = 0;
      param_1[3] = 7;
      *(undefined2 *)param_1 = 0;
    }
    param_3 = param_3 + 4;
  }
  return param_3;
}

