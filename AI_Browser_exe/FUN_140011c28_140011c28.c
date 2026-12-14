// FUN_140011c28 @ 140011c28

basic_filebuf<char,std::char_traits<char>_> *
FUN_140011c28(basic_filebuf<char,std::char_traits<char>_> *param_1,wchar_t *param_2,uint param_3,
             int param_4)

{
  longlong *plVar1;
  _iobuf *p_Var2;
  _Facet_base *p_Var3;
  undefined8 *puVar4;
  locale local_18 [8];
  longlong *local_10;
  
  if ((*(longlong *)(param_1 + 0x80) == 0) &&
     (p_Var2 = thunk_FUN_14002627c(param_2,param_3,param_4), p_Var2 != (_iobuf *)0x0)) {
    std::basic_filebuf<char,std::char_traits<char>_>::_Init(param_1,p_Var2,1);
    plVar1 = *(longlong **)(*(longlong *)(param_1 + 0x60) + 8);
    local_10 = plVar1;
    (**(code **)(*plVar1 + 8))(plVar1);
    p_Var3 = FUN_140009064(local_18);
    FUN_14000de44((longlong)param_1,(longlong *)p_Var3);
    if ((plVar1 != (longlong *)0x0) &&
       (puVar4 = (undefined8 *)(**(code **)(*plVar1 + 0x10))(plVar1), puVar4 != (undefined8 *)0x0))
    {
      (**(code **)*puVar4)(puVar4,1);
    }
  }
  else {
    param_1 = (basic_filebuf<char,std::char_traits<char>_> *)0x0;
  }
  return param_1;
}

