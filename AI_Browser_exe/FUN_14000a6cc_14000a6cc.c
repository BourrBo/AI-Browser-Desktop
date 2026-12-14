// FUN_14000a6cc @ 14000a6cc

undefined8 * FUN_14000a6cc(undefined8 *param_1,uint param_2)

{
  *param_1 = std::numpunct<unsigned_short>::vftable;
  FUN_14002d0c8((LPVOID)param_1[2]);
  FUN_14002d0c8((LPVOID)param_1[4]);
  FUN_14002d0c8((LPVOID)param_1[5]);
  *param_1 = std::_Facet_base::vftable;
  if ((param_2 & 1) != 0) {
    thunk_FUN_14002d0c8(param_1);
  }
  return param_1;
}

