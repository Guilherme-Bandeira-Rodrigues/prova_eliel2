    package com.gbr.prova_eliel.Entitys;

    import com.gbr.prova_eliel.Entitys.Enums.Status_Produto;
    import jakarta.persistence.*;

    import java.math.BigDecimal;

    @Entity
    public class ProdutoEntity {

        @Id
        @GeneratedValue (strategy = GenerationType.IDENTITY)
        private Long id;
        private String nome;
        private String descricao;
        private BigDecimal preco;
        @Enumerated(EnumType.STRING)
        private Status_Produto status_produto;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public Status_Produto getStatus_produto() {
            return status_produto;
        }

        public void setStatus_produto(Status_Produto status_produto) {
            this.status_produto = status_produto;
        }

        public BigDecimal getPreco() {
            return preco;
        }

        public void setPreco(BigDecimal preco) {
            this.preco = preco;
        }

        public String getDescricao() {
            return descricao;
        }

        public void setDescricao(String descricao) {
            this.descricao = descricao;
        }

        public String getNome() {
            return nome;
        }

        public void setNome(String nome) {
            this.nome = nome;
        }
    }
